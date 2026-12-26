package com.kryptic.student_management.Controllers;

import com.kryptic.student_management.Entity.Enrollment;
import com.kryptic.student_management.Repository.EnrollmentRepository;
import com.kryptic.student_management.Service.EnrollmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/enrollments")
public class EnrollmentController {

    @Autowired
    private EnrollmentService enrollmentService;

    @PostMapping("/create")
    public Enrollment createEnrollment(@RequestBody Enrollment enrollment){
        return enrollmentService.createEnrollment(enrollment);
    }

    @GetMapping
    public List<Enrollment> getEnrollments(){
        return enrollmentService.getAllEnrollment();
    }

    @GetMapping("/{id}")
    public Enrollment getEnrollmentById(@PathVariable Long id){
        return enrollmentService.getEnrollmentById(id);
    }

    @PutMapping("/{id}")
    public Enrollment updateEnrollment(@PathVariable Long id, @RequestBody Enrollment enrollment){
        return enrollmentService.updateEnrollment(id,enrollment);
    }

    @DeleteMapping("/{id}")
    public void deleteEnrollment(@PathVariable Long id){
        enrollmentService.deleteEnrollment(id);
    }
}
