package com.croplogic.croplogic.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.croplogic.croplogic.model.FarmerData;

public interface FarmerRepository extends JpaRepository<FarmerData, Long> {

    List<FarmerData> findByUserEmail(String email);

}