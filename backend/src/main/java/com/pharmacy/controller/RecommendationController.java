package com.pharmacy.controller;

import com.pharmacy.dto.RecommendationResponse;
import com.pharmacy.dto.SymptomRequest;
import com.pharmacy.model.Symptom;
import com.pharmacy.model.User;
import com.pharmacy.repository.SymptomRepository;
import com.pharmacy.service.RecommendationService;
import com.pharmacy.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api")
@Tag(name = "Symptoms & AI Recommendations", description = "Endpoints for symptom logging and AI medicine suggestions")
public class RecommendationController {

    private final RecommendationService recommendationService;
    private final UserService userService;
    private final SymptomRepository symptomRepository;

    public RecommendationController(RecommendationService recommendationService,
                                    UserService userService,
                                    SymptomRepository symptomRepository) {
        this.recommendationService = recommendationService;
        this.userService = userService;
        this.symptomRepository = symptomRepository;
    }

    @PostMapping("/recommendation/suggest")
    @Operation(summary = "Get AI-based medicine recommendations based on input symptoms")
    public ResponseEntity<List<RecommendationResponse>> suggestMedicines(
            @Valid @RequestBody SymptomRequest request,
            Principal principal) {
        
        User user = userService.findByUsername(principal.getName());
        List<RecommendationResponse> suggestions = recommendationService.recommendMedicines(user.getId(), request.getSymptomText());
        return ResponseEntity.ok(suggestions);
    }

    @PostMapping("/symptoms")
    @Operation(summary = "Log symptoms (returns the logged symptom record)")
    public ResponseEntity<Symptom> logSymptoms(
            @Valid @RequestBody SymptomRequest request,
            Principal principal) {
        
        User user = userService.findByUsername(principal.getName());
        // Since recommendMedicines automatically saves the symptom, we can just save it or call recommendation
        // Let's create a new Symptom object and save it directly.
        com.pharmacy.model.Patient patient = (com.pharmacy.model.Patient) user;
        Symptom symptom = new Symptom(patient, request.getSymptomText());
        Symptom saved = symptomRepository.save(symptom);
        return ResponseEntity.ok(saved);
    }

    @GetMapping("/symptoms")
    @Operation(summary = "List all symptoms recorded by the authenticated patient")
    public ResponseEntity<List<Symptom>> getPatientSymptoms(Principal principal) {
        User user = userService.findByUsername(principal.getName());
        List<Symptom> symptoms = symptomRepository.findByPatientIdOrderByDateRecordedDesc(user.getId());
        return ResponseEntity.ok(symptoms);
    }
}
