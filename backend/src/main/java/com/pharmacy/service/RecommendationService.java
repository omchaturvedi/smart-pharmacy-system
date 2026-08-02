package com.pharmacy.service;

import com.pharmacy.dto.RecommendationResponse;
import java.util.List;

public interface RecommendationService {
    List<RecommendationResponse> recommendMedicines(Long patientId, String symptomText);
}
