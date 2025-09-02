package com.arr.studentmanagementapp.controller;

import com.arr.studentmanagementapp.entity.Attendance;
import com.arr.studentmanagementapp.service.AttendanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/attendance")
public class AttendanceController {

    @Autowired
    private AttendanceService attendanceService;

    @PostMapping("/mark")
    public Attendance markAttendance(
            @RequestParam Long studentId,
            @RequestParam String status,
            @RequestParam String subject) {
        return attendanceService.markAttendance(studentId, status, subject);
    }

    @GetMapping("/student/{studentId}")
    public List<Attendance> getByStudent(@PathVariable Long studentId) {
        return attendanceService.getAttendanceByStudent(studentId);
    }

    @GetMapping("/date")
    public List<Attendance> getByDate(@RequestParam String date) {
        return attendanceService.getAttendanceByDate(LocalDate.parse(date));
    }

    @GetMapping
    public List<Attendance> getAll() {
        return attendanceService.getAllAttendance();
    }

    @PostMapping("/mark-bulk")
    public List<Attendance> markBulkAttendance(@RequestBody List<Attendance> attendanceList) {
        return attendanceService.markBulkAttendance(attendanceList);
    }
}