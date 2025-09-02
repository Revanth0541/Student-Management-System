package com.arr.studentmanagementapp.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long studentId;

    private String name;

    private String studentClass;

    private String emailId;
    private String phoneNumber;
    private String address;

    private int age;

    private String gender;

    private double feesPaid;
    private double feesDue;

    @ManyToOne
    @JoinColumn(name = "branch_id")
    @JsonBackReference("branch-student")
    private Branch branch;

    @OneToMany(mappedBy = "student", cascade = CascadeType.ALL)
    private List<Fees> feesHistory;
}
