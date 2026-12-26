package com.kryptic.student_management.Service;


import com.kryptic.student_management.Entity.Enrollment;
import com.kryptic.student_management.Repository.EnrollmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EnrollmentService {

    @Autowired
    private EnrollmentRepository enrollmentRepository;

    public List<Enrollment> getAllEnrollment(){
        return enrollmentRepository.findAll();
    }

    public Enrollment getEnrollmentById(Long id){
        return enrollmentRepository.findById(id).orElseThrow(()-> new RuntimeException("Not found!"));
    }

    public Enrollment createEnrollment(Enrollment enrollment){
        return enrollmentRepository.save(enrollment);
    }

    public Enrollment updateEnrollment(Long id, Enrollment updatedEnrollment){
        Enrollment currentEnrollment = enrollmentRepository.findById(id).orElseThrow(()-> new RuntimeException("Not found!"));
        currentEnrollment.setCourseId(updatedEnrollment.getCourseId());
        currentEnrollment.setEnrollmentDate(updatedEnrollment.getEnrollmentDate());
        currentEnrollment.setStudentId(updatedEnrollment.getStudentId());
        currentEnrollment.setStatus(updatedEnrollment.getStatus());

        return enrollmentRepository.save(currentEnrollment);
    }

    public String deleteEnrollment(Long id){
        if(!enrollmentRepository.existsById(id)){
            throw new RuntimeException("Not found!");
        }
        enrollmentRepository.deleteById(id);
        return "Deleted Successfully!";
    }
}
