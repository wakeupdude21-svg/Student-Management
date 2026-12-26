
package com.kryptic.student_management.Service;

import com.kryptic.student_management.Entity.Course;
import com.kryptic.student_management.Repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {

    @Autowired
    private CourseRepository courseRepository;

    public List<Course> getAllCourse(){
        return courseRepository.findAll();
    }

    public Course getCourseById(Long id){
        return courseRepository.findById(id).orElseThrow(()-> new RuntimeException("Not found!"));
    }

    public Course createCourse(Course course){
        return courseRepository.save(course);
    }

    public Course updateCourse(Long id, Course updatedCourse){
        Course currentCourse = courseRepository.findById(id).orElseThrow(()-> new RuntimeException("Not found!"));

        currentCourse.setCourseName(updatedCourse.getCourseName());
        currentCourse.setCourseCode(updatedCourse.getCourseCode());
        currentCourse.setDescription(updatedCourse.getDescription());
        currentCourse.setDuration(updatedCourse.getDuration());

        return courseRepository.save(currentCourse);
    }

    public String deleteCourse(Long id){
        if(!courseRepository.existsById(id)){
            throw new RuntimeException("Not found!");
        }
        courseRepository.deleteById(id);
        return "Deleted Successfully!";
    }
}
