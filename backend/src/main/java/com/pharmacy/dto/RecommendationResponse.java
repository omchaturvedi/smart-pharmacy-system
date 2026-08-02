package com.pharmacy.dto;

import java.util.List;

public class RecommendationResponse {

    private Long medicineId;
    private String name;
    private String composition;
    private String category;
    private Boolean requiresPrescription;
    private Double matchScore;
    private List<String> matchedKeywords;

    public RecommendationResponse() {
    }

    public RecommendationResponse(Long medicineId, String name, String composition,
                                  String category, Boolean requiresPrescription,
                                  Double matchScore, List<String> matchedKeywords) {
        this.medicineId = medicineId;
        this.name = name;
        this.composition = composition;
        this.category = category;
        this.requiresPrescription = requiresPrescription;
        this.matchScore = matchScore;
        this.matchedKeywords = matchedKeywords;
    }

    // Getters and Setters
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

    public String getComposition() {
        return composition;
    }

    public void setComposition(String composition) {
        this.composition = composition;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public Boolean getRequiresPrescription() {
        return requiresPrescription;
    }

    public void setRequiresPrescription(Boolean requiresPrescription) {
        this.requiresPrescription = requiresPrescription;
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
