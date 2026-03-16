package com.croplogic.croplogic.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.croplogic.croplogic.model.FarmerData;
import com.croplogic.croplogic.service.FarmerService;

@RestController
@RequestMapping("/api/farmers")
public class FarmerController {

    @Autowired
    private FarmerService farmerService;
    @PostMapping
    public FarmerData saveFarmer(@RequestBody FarmerData farmer,
                             @RequestParam String email) {
        return farmerService.saveFarmer(farmer, email);
    }
    @GetMapping
    public List<FarmerData> getFarmers(@RequestParam String email) {
        return farmerService.getFarmersByUser(email);
    }

    @PutMapping("/{id}")
    public FarmerData updateFarmer(@PathVariable Long id,
                               @RequestBody FarmerData farmer) {
        return farmerService.updateFarmer(id, farmer);
    }

    @DeleteMapping("/{id}")
    public void deleteFarmer(@PathVariable Long id) {
        farmerService.deleteFarmer(id);
    }
}