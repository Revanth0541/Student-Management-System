package com.arr.studentmanagementapp.controller;

import com.arr.studentmanagementapp.service.DashboardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    @Autowired
    private DashboardService dashboardService;

    @GetMapping("/metrics")
    public Map<String, Object> getMetrics() {
        return dashboardService.getDashboardMetrics();
    }
}
