package com.bloodbank.repository;

import com.bloodbank.model.BloodUnit;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BloodRepository extends JpaRepository<BloodUnit, Long> {
    List<BloodUnit> findByBloodGroup(String bloodGroup);
}