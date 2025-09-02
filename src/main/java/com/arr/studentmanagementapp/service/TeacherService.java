package com.arr.studentmanagementapp.service;

import com.arr.studentmanagementapp.entity.Branch;
import com.arr.studentmanagementapp.entity.Teacher;
import com.arr.studentmanagementapp.repository.BranchRepository;
import com.arr.studentmanagementapp.repository.TeacherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
public class TeacherService {
    @Autowired
    private TeacherRepository teacherRepository;

    public List<Teacher> getAllTeachers() {
        return teacherRepository.findAll();
    }

    public Teacher saveTeacher(Teacher teacher) {
        return teacherRepository.save(teacher);
    }

    public Teacher getTeacherById(Long id) {
        return teacherRepository.findById(id).orElse(null);
    }

    public void deleteTeacher(Long id) {
        teacherRepository.deleteById(id);
    }

    public Teacher updateTeacher(Long id, Teacher teacherDetails) {
        Teacher teacher = teacherRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Teacher not found"));

        teacher.setName(teacherDetails.getName());
        teacher.setSubjects(teacherDetails.getSubjects());
        teacher.setAge(teacherDetails.getAge());
        teacher.setGender(teacherDetails.getGender());
        teacher.setSalary(teacherDetails.getSalary());
        teacher.setBranch(teacherDetails.getBranch());

        return teacherRepository.save(teacher);
    }

    @Autowired
    private BranchRepository branchRepository;

    public List<Teacher> getAllHods() {
        return branchRepository.findAll().stream()
                .map(Branch::getHod)
                .filter(Objects::nonNull)
                .distinct() // avoid duplicates if any
                .collect(Collectors.toList());
    }

}
