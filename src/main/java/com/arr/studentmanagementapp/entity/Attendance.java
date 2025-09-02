package com.arr.studentmanagementapp.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Attendance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long attendanceId;

    private LocalDate date;

    private String status;

    private String subject;

    @ManyToOne
    @JoinColumn(name = "student_id")
    private Student student;
}
