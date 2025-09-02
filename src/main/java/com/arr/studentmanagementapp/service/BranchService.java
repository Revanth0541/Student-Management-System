package com.arr.studentmanagementapp.service;

import com.arr.studentmanagementapp.entity.Branch;
import com.arr.studentmanagementapp.entity.Student;
import com.arr.studentmanagementapp.entity.Teacher;
import com.arr.studentmanagementapp.repository.BranchRepository;
import com.arr.studentmanagementapp.repository.TeacherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class BranchService {
    @Autowired
    private BranchRepository branchRepository;

    @Autowired
    private TeacherRepository teacherRepository;

    public List<Branch> getAllBranches() {
        return branchRepository.findAll();
    }

    public Branch saveBranch(Branch branch) {
        return branchRepository.save(branch);
    }

    public Branch getBranchById(Long id) {
        return branchRepository.findById(id).orElse(null);
    }

    public void deleteBranch(Long id) {
        branchRepository.deleteById(id);
    }

    public Branch updateBranch(Long id, Branch branchDetails) {
        Branch branch = branchRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Branch not found"));
        branch.setBranchName(branchDetails.getBranchName());
        branch.setTotalFees(branchDetails.getTotalFees());
        return branchRepository.save(branch);
    }

    public Branch assignHod(Long branchId, Long teacherId) {
        Branch branch = branchRepository.findById(branchId)
                .orElseThrow(() -> new RuntimeException("Branch not found"));
        Teacher teacher = teacherRepository.findById(teacherId)
                .orElseThrow(() -> new RuntimeException("Teacher not found"));
        // Check if branch already has a HOD
        if (branch.getHod() != null) {
            throw new RuntimeException("This branch already has a HOD assigned.");
        }
        //Check if this teacher is already HOD for another branch
        List<Branch> allBranches = branchRepository.findAll();
        boolean isAlreadyHod = allBranches.stream()
                .anyMatch(b -> b.getHod() != null && b.getHod().getTeacherId().equals(teacherId));
        if (isAlreadyHod) {
            throw new RuntimeException("This teacher is already assigned as HOD for another branch.");
        }
        branch.setHod(teacher);
        return branchRepository.save(branch);
    }


    public Teacher getHodByBranchId(Long branchId) {
        Branch branch = branchRepository.findById(branchId)
                .orElseThrow(() -> new RuntimeException("Branch not found"));
        if (branch.getHod() == null) {
            throw new RuntimeException("No HOD assigned for this branch.");
        }
        return branch.getHod();
    }

    public List<Student> getStudentsByBranchId(Long branchId) {
        Branch branch = branchRepository.findById(branchId)
                .orElseThrow(() -> new RuntimeException("Branch not found"));
        return branch.getStudents();
    }

    public List<Teacher> getTeachersByBranchId(Long branchId) {
        Branch branch = branchRepository.findById(branchId)
                .orElseThrow(() -> new RuntimeException("Branch not found"));
        return branch.getTeachers();
    }

    public Map<String, Object> getBranchSummary(Long branchId) {
        Branch branch = branchRepository.findById(branchId)
                .orElseThrow(() -> new RuntimeException("Branch not found"));
        List<Student> students = branch.getStudents();
        int studentCount = students.size();
        double totalFeesCollected = students.stream()
                .mapToDouble(Student::getFeesPaid)
                .sum();
        double totalFeesExpected = branch.getTotalFees() * studentCount;
        // 🔐 Safe null check for HOD
        String hodName = branch.getHod() != null ? branch.getHod().getName() : "Not Assigned";
        Map<String, Object> summary = new HashMap<>();
        summary.put("branchName", branch.getBranchName());
        summary.put("studentCount", studentCount);
        summary.put("totalFeesCollected", totalFeesCollected);
        summary.put("totalFeesExpected", totalFeesExpected);
        summary.put("pendingAmount", totalFeesExpected - totalFeesCollected);
        summary.put("hodName", hodName);
        return summary;
    }

}
