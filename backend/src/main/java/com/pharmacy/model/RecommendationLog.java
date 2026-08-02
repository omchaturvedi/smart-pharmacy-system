package com.pharmacy.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;
import java.util.List;

@Document(collection = "ai_recommendation_logs")
public class RecommendationLog {

    @Id
    private String id;
    private Long patientId;
    private String symptomsInput;
    private List<RecommendedMedicineInfo> recommendedMedicines;
    private Boolean pythonServiceCalled;
    private LocalDateTime timestamp = LocalDateTime.now();

    public RecommendationLog() {
    }

    public RecommendationLog(Long patientId, String symptomsInput,
                             List<RecommendedMedicineInfo> recommendedMedicines,
                             Boolean pythonServiceCalled) {
        this.patientId = patientId;
        this.symptomsInput = symptomsInput;
        this.recommendedMedicines = recommendedMedicines;
        this.pythonServiceCalled = pythonServiceCalled;
        this.timestamp = LocalDateTime.now();
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Long getPatientId() {
        return patientId;
    }

    public void setPatientId(Long patientId) {
        this.patientId = patientId;
    }

    public String getSymptomsInput() {
        return symptomsInput;
    }

    public void setSymptomsInput(String symptomsInput) {
        this.symptomsInput = symptomsInput;
    }

    public List<RecommendedMedicineInfo> getRecommendedMedicines() {
        return recommendedMedicines;
    }

    public void setRecommendedMedicines(List<RecommendedMedicineInfo> recommendedMedicines) {
        this.recommendedMedicines = recommendedMedicines;
    }

    public Boolean getPythonServiceCalled() {
        return pythonServiceCalled;
    }

    public void setPythonServiceCalled(Boolean pythonServiceCalled) {
        this.pythonServiceCalled = pythonServiceCalled;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    // Nested Class for Detailed Recommendations
    public static class RecommendedMedicineInfo {
        private Long medicineId;
        private String name;
        private Double matchScore;
        private List<String> matchedKeywords;

        public RecommendedMedicineInfo() {
        }

        public RecommendedMedicineInfo(Long medicineId, String name, Double matchScore, List<String> matchedKeywords) {
            this.medicineId = medicineId;
            this.name = name;
            this.matchScore = matchScore;
            this.matchedKeywords = matchedKeywords;
        }

        public Long getMedicineId() {
            return medicineId;
        }

        public void setMedicineId(Long medicineId) {
            this.medicineId = medicineId;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public Double getMatchScore() {
            return matchScore;
        }

        public void setMatchScore(Double matchScore) {
            this.matchScore = matchScore;
        }

        public List<String> getMatchedKeywords() {
            return matchedKeywords;
        }

        public void setMatchedKeywords(List<String> matchedKeywords) {
            this.matchedKeywords = matchedKeywords;
        }
    }
}
