package com.arr.studentmanagementapp.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Teacher {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long teacherId;

    private String name;

    private String subjects;

    private int age;

    private String gender;

    private double salary;

    @ManyToOne
    @JoinColumn(name = "branch_id")
    @JsonBackReference("branch-teacher")
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Branch branch;
}
