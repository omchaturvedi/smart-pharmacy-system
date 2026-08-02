package com.pharmacy.service;

import com.pharmacy.dto.RecommendationResponse;
import com.pharmacy.model.Medicine;
import com.pharmacy.model.Patient;
import com.pharmacy.model.Symptom;
import com.pharmacy.repository.MedicineRepository;
import com.pharmacy.repository.PatientRepository;
import com.pharmacy.repository.SymptomRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import java.util.List;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class RecommendationServiceTest {

    @Mock
    private SymptomRepository symptomRepository;

    @Mock
    private PatientRepository patientRepository;

    @Mock
    private MedicineRepository medicineRepository;

    @Mock
    private RecommendationLogService logService;

    @InjectMocks
    private RecommendationServiceImpl recommendationService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testRecommendMedicines_JavaFallback_MatchesFever() {
        // Arrange
        Long patientId = 1L;
        String symptomText = "I have a sudden fever and headache";
        
        Patient patient = new Patient();
        patient.setId(patientId);
        patient.setName("John Doe");

        Medicine paracetamol = new Medicine("Paracetamol", "Acetaminophen 500mg", "Analgesic", false);
        paracetamol.setId(1L);

        when(patientRepository.findById(patientId)).thenReturn(Optional.of(patient));
        when(symptomRepository.save(any(Symptom.class))).thenAnswer(invocation -> invocation.getArgument(0));
        when(medicineRepository.findById(1L)).thenReturn(Optional.of(paracetamol));

        // Act
        List<RecommendationResponse> results = recommendationService.recommendMedicines(patientId, symptomText);

        // Assert
        assertNotNull(results);
        assertFalse(results.isEmpty());
        
        // Find if Paracetamol is recommended
        RecommendationResponse match = results.stream()
                .filter(r -> r.getMedicineId() == 1L)
                .findFirst()
                .orElse(null);

        assertNotNull(match);
        assertEquals("Paracetamol", match.getName());
        assertTrue(match.getMatchScore() > 0);
        assertTrue(match.getMatchedKeywords().contains("fever") || match.getMatchedKeywords().contains("headache"));

        verify(symptomRepository, times(1)).save(any(Symptom.class));
        verify(logService, times(1)).log(eq(patientId), eq(symptomText), anyList(), anyBoolean());
    }
}
