package com.arr.studentmanagementapp.repository;

import com.arr.studentmanagementapp.entity.Branch;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BranchRepository extends JpaRepository<Branch, Long> {
}
