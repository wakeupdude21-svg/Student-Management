package com.kryptic.student_management.Service;


import com.kryptic.student_management.Entity.Student;
import com.kryptic.student_management.Repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;


    //Read
    public List<Student> getStudent() {
        return studentRepository.findAll();
    }

    //Read
    public Student getStudentById(Long id){
        return studentRepository.findById(id).orElseThrow(()-> new RuntimeException("Not Found!"));
    }

    //Create
    public Student createStudent(Student student){
        return studentRepository.save(student);
    }

    //Update
    public Student updateStudent(Long id,Student updatedstudent){
        Student currentStudent = studentRepository.findById(id).orElseThrow(()-> new RuntimeException("Not Found!"));
        currentStudent.setFirstName(updatedstudent.getFirstName());
        currentStudent.setLastName(updatedstudent.getLastName());
        currentStudent.setEmail(updatedstudent.getEmail());
        currentStudent.setGender(updatedstudent.getGender());
        currentStudent.setPhoneNumber(updatedstudent.getPhoneNumber());
        currentStudent.setPassword(updatedstudent.getPassword());
        currentStudent.setRollNo(updatedstudent.getRollNo());
        currentStudent.setDateOfBirth(updatedstudent.getDateOfBirth());
        currentStudent.setEnrolledDate(updatedstudent.getEnrolledDate());

        return studentRepository.save(currentStudent);
    }

    //Delete
    public String deleteStudent(Long id){
        if (!studentRepository.existsById(id)){
            throw new RuntimeException("Not found!");
        }
        studentRepository.deleteById(id);
        return "Deleted Successfully!";
    }
}
