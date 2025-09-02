package com.arr.studentmanagementapp.service;

import com.arr.studentmanagementapp.entity.Branch;
import com.arr.studentmanagementapp.entity.Fees;
import com.arr.studentmanagementapp.entity.Student;
import com.arr.studentmanagementapp.repository.BranchRepository;
import com.arr.studentmanagementapp.repository.FeesRepository;
import com.arr.studentmanagementapp.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private BranchRepository branchRepository;

    @Autowired
    private FeesRepository feesRepository;

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Student saveStudent(Student student) {
        // Fetch branch with fees info
        Branch branch = student.getBranch();
        if (branch == null || branch.getBranchId() == null) {
            throw new RuntimeException("Student must have a valid branch with ID");
        }

        // Get full branch entity from DB (in case only ID is passed)
        branch = branchRepository.findById(branch.getBranchId())
                .orElseThrow(() -> new RuntimeException("Branch not found"));

        // Set branch and calculate feesDue
        student.setBranch(branch);
        double totalFees = branch.getTotalFees();
        student.setFeesDue(totalFees - student.getFeesPaid());

        // Save the student
        Student savedStudent = studentRepository.save(student);

        // Optional: Save a new Fees transaction record
        Fees fees = new Fees();
        fees.setStudent(savedStudent);
        fees.setStudentName(savedStudent.getName());
        fees.setPaymentDone(savedStudent.getFeesPaid());
        fees.setDueBill(savedStudent.getFeesDue());
        fees.setBranch(branch);

        feesRepository.save(fees); // Save the fees record

        return savedStudent;
    }

    public Student getStudentById(Long id) {
        return studentRepository.findById(id).orElse(null);
    }

    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }

    public Student updateStudent(Long id, Student studentDetails) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        student.setName(studentDetails.getName());
        student.setEmailId(studentDetails.getEmailId());
        student.setPhoneNumber(studentDetails.getPhoneNumber());
        student.setAddress(studentDetails.getAddress());
        student.setStudentClass(studentDetails.getStudentClass());
        student.setAge(studentDetails.getAge());
        student.setGender(studentDetails.getGender());
        student.setBranch(studentDetails.getBranch());
        student.setFeesPaid(studentDetails.getFeesPaid());
        student.setFeesDue(studentDetails.getFeesDue());
        student.setFeesHistory(studentDetails.getFeesHistory());

        return studentRepository.save(student);
    }


}
