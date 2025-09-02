package com.arr.studentmanagementapp.service;

import com.arr.studentmanagementapp.entity.Attendance;
import com.arr.studentmanagementapp.entity.Student;
import com.arr.studentmanagementapp.repository.AttendanceRepository;
import com.arr.studentmanagementapp.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class AttendanceService {

    @Autowired
    private AttendanceRepository attendanceRepository;

    @Autowired
    private StudentRepository studentRepository;

    public Attendance markAttendance(Long studentId, String status, String subject) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        Attendance attendance = new Attendance();
        attendance.setStudent(student);
        attendance.setStatus(status);
        attendance.setSubject(subject);
        attendance.setDate(LocalDate.now());

        return attendanceRepository.save(attendance);
    }

    public List<Attendance> getAttendanceByStudent(Long studentId) {
        return attendanceRepository.findByStudentStudentId(studentId);
    }

    public List<Attendance> getAttendanceByDate(LocalDate date) {
        return attendanceRepository.findByDate(date);
    }

    public List<Attendance> getAllAttendance() {
        return attendanceRepository.findAll();
    }

    public List<Attendance> markBulkAttendance(List<Attendance> attendanceList) {
        for (Attendance att : attendanceList) {
            if (att.getStudent() == null || att.getStudent().getStudentId() == null) {
                throw new RuntimeException("Each attendance must include a valid student ID");
            }

            Student student = studentRepository.findById(att.getStudent().getStudentId())
                    .orElseThrow(() -> new RuntimeException("Student not found with ID: " + att.getStudent().getStudentId()));
            att.setStudent(student);

            if (att.getDate() == null) {
                att.setDate(LocalDate.now());
            }
        }

        return attendanceRepository.saveAll(attendanceList);
    }
}
