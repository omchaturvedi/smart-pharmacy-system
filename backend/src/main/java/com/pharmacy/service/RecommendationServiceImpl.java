package com.pharmacy.service;

import com.pharmacy.dto.RecommendationResponse;
import com.pharmacy.exception.ResourceNotFoundException;
import com.pharmacy.model.Medicine;
import com.pharmacy.model.Patient;
import com.pharmacy.model.Symptom;
import com.pharmacy.repository.MedicineRepository;
import com.pharmacy.repository.PatientRepository;
import com.pharmacy.repository.SymptomRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class RecommendationServiceImpl implements RecommendationService {

    private static final Logger logger = LoggerFactory.getLogger(RecommendationServiceImpl.class);
    private static final String PYTHON_SERVICE_URL = "http://localhost:5000/predict";

    private final SymptomRepository symptomRepository;
    private final PatientRepository patientRepository;
    private final MedicineRepository medicineRepository;
    private final RecommendationLogService logService;
    private final RestTemplate restTemplate;

    // Predefined Keyword-to-Medicine Mapping for Java Fallback Engine (Option A)
    private static final Map<String, List<Long>> SYMPTOM_TO_MEDICINE_MAP = new HashMap<>();

    static {
        SYMPTOM_TO_MEDICINE_MAP.put("fever", List.of(1L, 4L)); // Paracetamol, Ibuprofen
        SYMPTOM_TO_MEDICINE_MAP.put("headache", List.of(1L, 4L));
        SYMPTOM_TO_MEDICINE_MAP.put("pain", List.of(1L, 4L));
        SYMPTOM_TO_MEDICINE_MAP.put("ache", List.of(1L, 4L));
        SYMPTOM_TO_MEDICINE_MAP.put("flu", List.of(1L));
        SYMPTOM_TO_MEDICINE_MAP.put("cold", List.of(1L, 3L));
        SYMPTOM_TO_MEDICINE_MAP.put("infection", List.of(2L));
        SYMPTOM_TO_MEDICINE_MAP.put("throat", List.of(2L));
        SYMPTOM_TO_MEDICINE_MAP.put("allergy", List.of(3L));
        SYMPTOM_TO_MEDICINE_MAP.put("sneezing", List.of(3L));
        SYMPTOM_TO_MEDICINE_MAP.put("runny", List.of(3L));
        SYMPTOM_TO_MEDICINE_MAP.put("nose", List.of(3L));
        SYMPTOM_TO_MEDICINE_MAP.put("itching", List.of(3L));
        SYMPTOM_TO_MEDICINE_MAP.put("diabetes", List.of(5L));
        SYMPTOM_TO_MEDICINE_MAP.put("sugar", List.of(5L));
        SYMPTOM_TO_MEDICINE_MAP.put("insulin", List.of(5L));
        SYMPTOM_TO_MEDICINE_MAP.put("reflux", List.of(6L));
        SYMPTOM_TO_MEDICINE_MAP.put("heartburn", List.of(6L));
        SYMPTOM_TO_MEDICINE_MAP.put("stomach", List.of(6L));
        SYMPTOM_TO_MEDICINE_MAP.put("acid", List.of(6L));
        SYMPTOM_TO_MEDICINE_MAP.put("cholesterol", List.of(7L));
        SYMPTOM_TO_MEDICINE_MAP.put("heart", List.of(7L));
        SYMPTOM_TO_MEDICINE_MAP.put("asthma", List.of(8L));
        SYMPTOM_TO_MEDICINE_MAP.put("breathing", List.of(8L));
        SYMPTOM_TO_MEDICINE_MAP.put("breath", List.of(8L));
        SYMPTOM_TO_MEDICINE_MAP.put("wheezing", List.of(8L));
    }

    public RecommendationServiceImpl(SymptomRepository symptomRepository,
                                     PatientRepository patientRepository,
                                     MedicineRepository medicineRepository,
                                     RecommendationLogService logService) {
        this.symptomRepository = symptomRepository;
        this.patientRepository = patientRepository;
        this.medicineRepository = medicineRepository;
        this.logService = logService;
        this.restTemplate = new RestTemplate();
    }

    @Override
    public List<RecommendationResponse> recommendMedicines(Long patientId, String symptomText) {
        // 1. Fetch Patient and Save Symptom Record in MySQL/H2
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found with ID: " + patientId));

        Symptom symptom = new Symptom(patient, symptomText);
        symptomRepository.save(symptom);

        List<RecommendationResponse> recommendations = new ArrayList<>();
        boolean pythonCalled = false;

        // 2. Try Calling Python NLP Recommendation microservice (Option B)
        try {
            logger.info("Calling Python AI recommendation microservice at: {}", PYTHON_SERVICE_URL);
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            Map<String, String> requestBody = new HashMap<>();
            requestBody.put("symptoms", symptomText);

            HttpEntity<Map<String, String>> entity = new HttpEntity<>(requestBody, headers);

            // Fetch list of recommendation responses from Python service
            ResponseEntity<List<PythonRecommendationDto>> response = restTemplate.exchange(
                    PYTHON_SERVICE_URL,
                    HttpMethod.POST,
                    entity,
                    new ParameterizedTypeReference<List<PythonRecommendationDto>>() {}
            );

            if (response.getStatusCode() == HttpStatus.OK && response.getBody() != null) {
                pythonCalled = true;
                List<PythonRecommendationDto> body = response.getBody();
                for (PythonRecommendationDto dto : body) {
                    Medicine med = medicineRepository.findById(dto.getMedicineId()).orElse(null);
                    if (med != null) {
                        recommendations.add(new RecommendationResponse(
                                med.getId(),
                                med.getName(),
                                med.getComposition(),
                                med.getCategory(),
                                med.getRequiresPrescription(),
                                dto.getScore(),
                                dto.getMatchedKeywords()
                        ));
                    }
                }
            }
        } catch (RestClientException e) {
            // Option B offline - fallback to Option A (Java Rule-based Similarity Engine)
            logger.warn("Python AI microservice is offline or returned error. Falling back to Java NLP similarity engine. Error: {}", e.getMessage());
        }

        // 3. Fallback: Java Keyword-Matching Recommendation Engine (Option A)
        if (recommendations.isEmpty()) {
            recommendations = runJavaRecommendationEngine(symptomText);
        }

        // Sort recommendations by match score descending
        recommendations.sort(Comparator.comparingDouble(RecommendationResponse::getMatchScore).reversed());

        // 4. Log the recommendation request/response (polymorphic NoSQL/SQL logger)
        try {
            logService.log(patientId, symptomText, recommendations, pythonCalled);
        } catch (Exception e) {
            logger.error("Failed to write recommendation log: {}", e.getMessage());
        }

        return recommendations;
    }

    private List<RecommendationResponse> runJavaRecommendationEngine(String symptomText) {
        List<RecommendationResponse> results = new ArrayList<>();
        if (symptomText == null || symptomText.trim().isEmpty()) {
            return results;
        }

        // Tokenize and clean input symptoms
        Set<String> tokens = Arrays.stream(symptomText.toLowerCase().split("\\W+"))
                .filter(word -> word.length() > 2)
                .filter(word -> !isStopWord(word))
                .collect(Collectors.toSet());

        Map<Long, List<String>> medicineMatches = new HashMap<>();
        Map<Long, Double> scores = new HashMap<>();

        for (String token : tokens) {
            // Find matches in our symptom map
            for (Map.Entry<String, List<Long>> entry : SYMPTOM_TO_MEDICINE_MAP.entrySet()) {
                if (token.contains(entry.getKey()) || entry.getKey().contains(token)) {
                    for (Long medId : entry.getValue()) {
                        medicineMatches.computeIfAbsent(medId, k -> new ArrayList<>()).add(entry.getKey());
                    }
                }
            }
        }

        // Calculate scores (Jaccard similarity style)
        for (Map.Entry<Long, List<String>> entry : medicineMatches.entrySet()) {
            Long medId = entry.getKey();
            List<String> matched = entry.getValue();
            double score = (double) matched.size() / Math.max(1, tokens.size());
            // Cap score at 0.99 for Java engine
            scores.put(medId, Math.min(0.99, score));
        }

        // Build Response List
        for (Map.Entry<Long, Double> entry : scores.entrySet()) {
            Long medId = entry.getKey();
            Double score = entry.getValue();
            Medicine med = medicineRepository.findById(medId).orElse(null);
            if (med != null) {
                results.add(new RecommendationResponse(
                        med.getId(),
                        med.getName(),
                        med.getComposition(),
                        med.getCategory(),
                        med.getRequiresPrescription(),
                        score,
                        medicineMatches.get(medId)
                ));
            }
        }

        // If no matches found, suggest Paracetamol as default with low score
        if (results.isEmpty()) {
            Medicine paracetamol = medicineRepository.findById(1L).orElse(null);
            if (paracetamol != null) {
                results.add(new RecommendationResponse(
                        paracetamol.getId(),
                        paracetamol.getName(),
                        paracetamol.getComposition(),
                        paracetamol.getCategory(),
                        paracetamol.getRequiresPrescription(),
                        0.10,
                        List.of("general-health")
                ));
            }
        }

        return results;
    }

    private boolean isStopWord(String word) {
        List<String> stopWords = List.of("have", "some", "with", "from", "that", "this", "painful", "feeling", "very");
        return stopWords.contains(word);
    }

    // Helper static class to deserialize python microservice output
    public static class PythonRecommendationDto {
        private Long medicineId;
        private Double score;
        private List<String> matchedKeywords;

        public PythonRecommendationDto() {
        }

        public Long getMedicineId() {
            return medicineId;
        }

        public void setMedicineId(Long medicineId) {
            this.medicineId = medicineId;
        }

        public Double getScore() {
            return score;
        }

        public void setScore(Double score) {
            this.score = score;
        }

        public List<String> getMatchedKeywords() {
            return matchedKeywords;
        }

        public void setMatchedKeywords(List<String> matchedKeywords) {
            this.matchedKeywords = matchedKeywords;
        }
    }
}
