package com.bloodbank.controller;

import com.bloodbank.model.BloodRequest;
import com.bloodbank.service.BloodRequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/request")
public class BloodRequestController {

    @Autowired
    private BloodRequestService bloodRequestService;

    @PostMapping("/create")
    public BloodRequest createRequest(@RequestBody BloodRequest request) {
        return bloodRequestService.createRequest(request);
    }

    @GetMapping("/all")
    public List<BloodRequest> getAllRequests() {
        return bloodRequestService.getAllRequests();
    }

    @GetMapping("/pending")
    public List<BloodRequest> getPendingRequests() {
        return bloodRequestService.getPendingRequests();
    }

    @GetMapping("/critical")
    public List<BloodRequest> getCriticalRequests() {
        return bloodRequestService.getCriticalRequests();
    }

    @PatchMapping("/approve/{id}")
    public BloodRequest approveRequest(@PathVariable Long id) {
        return bloodRequestService.approveRequest(id);
    }
}