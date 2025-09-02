package com.arr.studentmanagementapp.controller;

import com.arr.studentmanagementapp.entity.Fees;
import com.arr.studentmanagementapp.service.FeesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/fees")
public class FeesController {
    @Autowired
    private FeesService feesService;

    @GetMapping
    public List<Fees> getAll() {
        return feesService.getAllFees();
    }

    @PostMapping
    public Fees save(@RequestBody Fees fees) {
        return feesService.saveFees(fees);
    }

    @GetMapping("/{id}")
    public Fees getById(@PathVariable Long id) {
        return feesService.getFeesById(id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        feesService.deleteFees(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Fees> updateFees(@PathVariable Long id, @RequestBody Fees fees) {
        return ResponseEntity.ok(feesService.updateFees(id, fees));
    }

}
