package com.croplogic.croplogic.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import com.croplogic.croplogic.model.FarmerData;
import com.croplogic.croplogic.repository.FarmerRepository;
import com.croplogic.croplogic.repository.UserRepository;
import com.croplogic.croplogic.model.User;
@Service
public class FarmerService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private FarmerRepository farmerRepository;

    public FarmerData saveFarmer(FarmerData farmer, String email) {

    User user = userRepository.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("User not found"));

    farmer.setUser(user);

       // Intelligent Calculation Logic

        if (farmer.getCropName().equalsIgnoreCase("rice")) {

            farmer.setWaterRequired(farmer.getLandArea() * 5000);
            farmer.setEstimatedProfit(farmer.getLandArea() * 20000);
            farmer.setFertilizerSuggestion("Urea + DAP");

        } else if (farmer.getCropName().equalsIgnoreCase("cotton")) {

            farmer.setWaterRequired(farmer.getLandArea() * 3000);
            farmer.setEstimatedProfit(farmer.getLandArea() * 15000);
            farmer.setFertilizerSuggestion("Potassium Based Fertilizer");

        } else {

            farmer.setWaterRequired(farmer.getLandArea() * 2000);
            farmer.setEstimatedProfit(farmer.getLandArea() * 10000);
            farmer.setFertilizerSuggestion("General Fertilizer");
        }

        return farmerRepository.save(farmer);
    }

    public FarmerData updateFarmer(Long id, FarmerData updatedFarmer) {

    FarmerData existingFarmer = farmerRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Farmer not found"));

    existingFarmer.setCropName(updatedFarmer.getCropName());
    existingFarmer.setLandArea(updatedFarmer.getLandArea());
    existingFarmer.setSoilType(updatedFarmer.getSoilType());

    // Recalculate values
    if (updatedFarmer.getCropName().equalsIgnoreCase("rice")) {
        existingFarmer.setWaterRequired(updatedFarmer.getLandArea() * 5000);
        existingFarmer.setEstimatedProfit(updatedFarmer.getLandArea() * 20000);
        existingFarmer.setFertilizerSuggestion("Urea + DAP");
    } else if (updatedFarmer.getCropName().equalsIgnoreCase("cotton")) {
        existingFarmer.setWaterRequired(updatedFarmer.getLandArea() * 3000);
        existingFarmer.setEstimatedProfit(updatedFarmer.getLandArea() * 15000);
        existingFarmer.setFertilizerSuggestion("Potassium Based Fertilizer");
    } else {
        existingFarmer.setWaterRequired(updatedFarmer.getLandArea() * 2000);
        existingFarmer.setEstimatedProfit(updatedFarmer.getLandArea() * 10000);
        existingFarmer.setFertilizerSuggestion("General Fertilizer");
      }
      return farmerRepository.save(existingFarmer);
    }

    public List<FarmerData> getFarmersByUser(String email) {
        return farmerRepository.findByUserEmail(email);
    }

    public void deleteFarmer(Long id) {
        farmerRepository.deleteById(id);
    } 
}