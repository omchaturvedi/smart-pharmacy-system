package com.pharmacy.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class SymptomRequest {

    @NotBlank(message = "Symptom description cannot be empty")
    @Size(max = 500, message = "Symptom description must not exceed 500 characters")
    private String symptomText;

    public SymptomRequest() {
    }

    public String getSymptomText() {
        return symptomText;
    }

    public void setSymptomText(String symptomText) {
        this.symptomText = symptomText;
    }
}
