package com.arr.studentmanagementapp.service;

import com.arr.studentmanagementapp.entity.Fees;
import com.arr.studentmanagementapp.repository.FeesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FeesService {
    @Autowired
    private FeesRepository feesRepository;

    public List<Fees> getAllFees() {
        return feesRepository.findAll();
    }

    public Fees saveFees(Fees fees) {
        return feesRepository.save(fees);
    }

    public Fees getFeesById(Long id) {
        return feesRepository.findById(id).orElse(null);
    }

    public void deleteFees(Long id) {
        feesRepository.deleteById(id);
    }

    public Fees updateFees(Long id, Fees feesDetails) {
        Fees fees = feesRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Fees not found"));
        fees.setPaymentId(feesDetails.getPaymentId());
        fees.setDueBill(feesDetails.getDueBill());
        fees.setPaymentDone(feesDetails.getPaymentDone());
        fees.setStudentName(feesDetails.getStudentName());
        return feesRepository.save(fees);
    }
}
