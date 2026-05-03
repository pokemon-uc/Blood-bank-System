package com.bloodbank.service;

import com.bloodbank.model.BloodRequest;
import com.bloodbank.repository.BloodRequestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BloodRequestService {

    @Autowired
    private BloodRequestRepository bloodRequestRepository;

    public BloodRequest createRequest(BloodRequest request) {
        request.setStatus("PENDING");
        return bloodRequestRepository.save(request);
    }

    public List<BloodRequest> getAllRequests() {
        return bloodRequestRepository.findAll();
    }

    public List<BloodRequest> getPendingRequests() {
        return bloodRequestRepository.findByStatus("PENDING");
    }

    public List<BloodRequest> getCriticalRequests() {
        return bloodRequestRepository.findByPriority("CRITICAL");
    }

    public BloodRequest approveRequest(Long id) {
        BloodRequest request = bloodRequestRepository
                .findById(id).orElse(null);
        if (request != null) {
            request.setStatus("APPROVED");
            return bloodRequestRepository.save(request);
        }
        return null;
    }
}