package com.croplogic.croplogic.model;

import jakarta.persistence.*;

@Entity
@Table(name = "farmer_data")
public class FarmerData {

    @ManyToOne
    @JoinColumn(name = "user_id")
        private User user;
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String cropName;
    private Double landArea;
    private String soilType;
    private Double waterRequired;
    private Double estimatedProfit;
    private String fertilizerSuggestion;

    public FarmerData() {}

    public FarmerData(String cropName, Double landArea, String soilType, Double waterRequired, Double estimatedProfit) {
        this.cropName = cropName;
        this.landArea = landArea;
        this.soilType = soilType;
        this.waterRequired = waterRequired;
        this.estimatedProfit = estimatedProfit;
    }

    public Long getId() { return id; }

    public String getCropName() { return cropName; }
    public void setCropName(String cropName) { this.cropName = cropName; }

    public Double getLandArea() { return landArea; }
    public void setLandArea(Double landArea) { this.landArea = landArea; }

    public String getSoilType() { return soilType; }
    public void setSoilType(String soilType) { this.soilType = soilType; }

    public User getUser() { return user;  }
    public void setUser(User user) { this.user = user; }
    
    public Double getWaterRequired() { return waterRequired; }
    public void setWaterRequired(Double waterRequired) { this.waterRequired = waterRequired; }

    public Double getEstimatedProfit() { return estimatedProfit; }
    public void setEstimatedProfit(Double estimatedProfit) { this.estimatedProfit = estimatedProfit; }

    public String getFertilizerSuggestion() {
        return fertilizerSuggestion;
    }

    public void setFertilizerSuggestion(String fertilizerSuggestion) {
        this.fertilizerSuggestion = fertilizerSuggestion;
    }
}