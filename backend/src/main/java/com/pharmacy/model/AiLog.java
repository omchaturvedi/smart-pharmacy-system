package com.pharmacy.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "ai_logs")
public class AiLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "patient_id", nullable = false)
    private Long patientId;

    @Column(name = "symptoms_input", nullable = false, length = 1000)
    private String symptomsInput;

    @Column(name = "recommended_medicines", nullable = false, length = 2000)
    private String recommendedMedicines; // Stored as a JSON string or text

    @Column(name = "python_service_called", nullable = false)
    private Boolean pythonServiceCalled;

    @Column(nullable = false)
    private LocalDateTime timestamp = LocalDateTime.now();

    public AiLog() {
    }

    public AiLog(Long patientId, String symptomsInput, String recommendedMedicines, Boolean pythonServiceCalled) {
        this.patientId = patientId;
        this.symptomsInput = symptomsInput;
        this.recommendedMedicines = recommendedMedicines;
        this.pythonServiceCalled = pythonServiceCalled;
        this.timestamp = LocalDateTime.now();
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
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

    public String getRecommendedMedicines() {
        return recommendedMedicines;
    }

    public void setRecommendedMedicines(String recommendedMedicines) {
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
}
