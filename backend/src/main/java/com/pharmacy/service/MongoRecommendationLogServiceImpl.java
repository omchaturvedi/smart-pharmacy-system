package com.pharmacy.service;

import com.pharmacy.dto.RecommendationResponse;
import com.pharmacy.model.RecommendationLog;
import com.pharmacy.repository.mongodb.RecommendationLogRepository;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Profile("mongodb")
public class MongoRecommendationLogServiceImpl implements RecommendationLogService {

    private final RecommendationLogRepository repository;

    public MongoRecommendationLogServiceImpl(RecommendationLogRepository repository) {
        this.repository = repository;
    }

    @Override
    public void log(Long patientId, String symptomsInput, List<RecommendationResponse> recommendations, boolean pythonServiceCalled) {
        List<RecommendationLog.RecommendedMedicineInfo> infoList = recommendations.stream()
                .map(r -> new RecommendationLog.RecommendedMedicineInfo(
                        r.getMedicineId(),
                        r.getName(),
                        r.getMatchScore(),
                        r.getMatchedKeywords()
                ))
                .collect(Collectors.toList());

        RecommendationLog log = new RecommendationLog(patientId, symptomsInput, infoList, pythonServiceCalled);
        repository.save(log);
    }
}
