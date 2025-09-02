package com.arr.studentmanagementapp.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Branch {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long branchId;

    private String branchName;

    private double totalFees;

    @OneToMany(mappedBy = "branch", cascade = CascadeType.ALL)
    @JsonManagedReference("branch-student")
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private List<Student> students;

    @OneToMany(mappedBy = "branch", cascade = CascadeType.ALL)
    @JsonManagedReference("branch-teacher")
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private List<Teacher> teachers;

    @OneToOne
    @JoinColumn(name = "hod_id")
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Teacher hod;

    @OneToMany(mappedBy = "branch")
    @JsonManagedReference("branch-fees")
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private List<Fees> feesList;
}
