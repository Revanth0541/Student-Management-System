package com.arr.studentmanagementapp.service;

import com.arr.studentmanagementapp.entity.Fees;
import com.arr.studentmanagementapp.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class DashboardService {

    @Autowired private StudentRepository studentRepository;
    @Autowired private TeacherRepository teacherRepository;
    @Autowired private BranchRepository branchRepository;
    @Autowired private FeesRepository feesRepository;

    public Map<String, Object> getDashboardMetrics() {
        long totalStudents = studentRepository.count();
        long totalTeachers = teacherRepository.count();
        long totalBranches = branchRepository.count();

        double totalFeesCollected = feesRepository.findAll().stream()
                .mapToDouble(Fees::getPaymentDone)
                .sum();

        double totalFeesDue = feesRepository.findAll().stream()
                .mapToDouble(Fees::getDueBill)
                .sum();

        Map<String, Object> metrics = new HashMap<>();
        metrics.put("totalStudents", totalStudents);
        metrics.put("totalTeachers", totalTeachers);
        metrics.put("totalBranches", totalBranches);
        metrics.put("totalFeesCollected", totalFeesCollected);
        metrics.put("totalFeesDue", totalFeesDue);
        metrics.put("totalRevenueExpected", totalFeesCollected + totalFeesDue);

        return metrics;
    }
}
