package com.bloodbank.service;

import com.bloodbank.model.BloodUnit;
import com.bloodbank.repository.BloodRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class BloodService {

    @Autowired
    private BloodRepository bloodRepository;

    public BloodUnit checkAvailability(String group) {
        List<BloodUnit> units = bloodRepository.findByBloodGroup(group);

        if (units == null || units.isEmpty()) {
            return null;
        }

        return units.stream()
                .filter(u -> u.getExpiryDate() != null)
                .filter(u -> u.getExpiryDate().isAfter(LocalDate.now()))
                .findFirst()
                .orElse(null);
    }

    public List<BloodUnit> getAllAvailable() {
        List<BloodUnit> all = bloodRepository.findAll();

        return all.stream()
                .filter(unit -> unit.getExpiryDate() != null)
                .filter(unit -> unit.getExpiryDate().isAfter(LocalDate.now()))
                .toList();
    }
}