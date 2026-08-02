package com.pharmacy.service;

import com.pharmacy.dto.RecommendationResponse;
import com.pharmacy.model.AiLog;
import com.pharmacy.repository.AiLogRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Profile("!mongodb")
public class MySQLRecommendationLogServiceImpl implements RecommendationLogService {

    private static final Logger logger = LoggerFactory.getLogger(MySQLRecommendationLogServiceImpl.class);
    private final AiLogRepository repository;

    public MySQLRecommendationLogServiceImpl(AiLogRepository repository) {
        this.repository = repository;
    }

    @Override
    public void log(Long patientId, String symptomsInput, List<RecommendationResponse> recommendations, boolean pythonServiceCalled) {
        // Build a serialized string representation of the recommended medicines
        String serialized = recommendations.stream()
                .map(r -> String.format("[%d: %s (Score: %.2f)]", r.getMedicineId(), r.getName(), r.getMatchScore()))
                .collect(Collectors.joining(", "));

        logger.info("Logging AI recommendation to MySQL/H2 for Patient ID: {} - symptoms: '{}' - medicines: {}",
                patientId, symptomsInput, serialized);

        AiLog log = new AiLog(patientId, symptomsInput, serialized, pythonServiceCalled);
        repository.save(log);
    }
}
