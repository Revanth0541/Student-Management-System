package com.arr.studentmanagementapp.controller;

import com.arr.studentmanagementapp.entity.Branch;
import com.arr.studentmanagementapp.entity.Student;
import com.arr.studentmanagementapp.entity.Teacher;
import com.arr.studentmanagementapp.service.BranchService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/branches")
public class BranchController {
    @Autowired
    private BranchService branchService;

    @GetMapping
    public List<Branch> getAll() {
        return branchService.getAllBranches();
    }

    @PostMapping
    public Branch save(@RequestBody Branch branch) {
        return branchService.saveBranch(branch);
    }

    @GetMapping("/{id}")
    public Branch getById(@PathVariable Long id) {
        return branchService.getBranchById(id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        branchService.deleteBranch(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Branch> updateBranch(@PathVariable Long id, @RequestBody Branch branch) {
        Branch updated = branchService.updateBranch(id, branch);
        return ResponseEntity.ok(updated);
    }

    @PutMapping("/{branchId}/assign-hod/{teacherId}")
    public Branch assignHod(@PathVariable Long branchId, @PathVariable Long teacherId) {
        return branchService.assignHod(branchId, teacherId);
    }

    @GetMapping("/{branchId}/hod")
    public ResponseEntity<Teacher> getHodByBranchId(@PathVariable Long branchId) {
        Teacher hod = branchService.getHodByBranchId(branchId);
        return ResponseEntity.ok(hod);
    }

    @GetMapping("/{branchId}/students")
    public List<Student> getBranchStudents(@PathVariable Long branchId) {
        return branchService.getStudentsByBranchId(branchId);
    }

    @GetMapping("/{branchId}/teachers")
    public List<Teacher> getBranchTeachers(@PathVariable Long branchId) {
        return branchService.getTeachersByBranchId(branchId);
    }

    @GetMapping("/{branchId}/summary")
    public Map<String, Object> getBranchSummary(@PathVariable Long branchId) {
        return branchService.getBranchSummary(branchId);
    }

}
