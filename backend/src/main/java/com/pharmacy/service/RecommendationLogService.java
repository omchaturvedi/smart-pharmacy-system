package com.pharmacy.service;

import com.pharmacy.dto.RecommendationResponse;
import java.util.List;

public interface RecommendationLogService {
    void log(Long patientId, String symptomsInput, List<RecommendationResponse> recommendations, boolean pythonServiceCalled);
}
