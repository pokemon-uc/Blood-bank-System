package com.bloodbank.controller;

import com.bloodbank.model.BloodUnit;
import com.bloodbank.repository.BloodRepository;
import com.bloodbank.service.BloodService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/blood")
public class BloodController {

    @Autowired
    private BloodService bloodService;

    @Autowired
    private BloodRepository bloodRepository;

    @GetMapping("/all")
    public List<BloodUnit> getAllBlood() {
        return bloodService.getAllAvailable();
    }

    @GetMapping("/availability")
    public BloodUnit checkAvailability(@RequestParam String group) {
        return bloodService.checkAvailability(group);
    }

    @PostMapping("/add")
    public BloodUnit addBlood(@RequestBody BloodUnit bloodUnit) {
        return bloodRepository.save(bloodUnit);
    }
}