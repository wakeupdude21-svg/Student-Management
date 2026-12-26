
package com.kryptic.student_management.Service;

import com.kryptic.student_management.Entity.Department;
import com.kryptic.student_management.Repository.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentService {

    @Autowired
    private DepartmentRepository departmentRepository;

    public List<Department> getAllDepartment(){
        return departmentRepository.findAll();
    }

    public Department getDepartmentById(Long id){
        return departmentRepository.findById(id).orElseThrow(()-> new RuntimeException("Not found!"));
    }

    public Department createDepartment(Department department){
        return departmentRepository.save(department);
    }

    public Department updateDepartment(Long id, Department updatedDepartment){
        Department currentDepartment = departmentRepository.findById(id).orElseThrow(()-> new RuntimeException("Not found!"));

        currentDepartment.setDepartmentName(updatedDepartment.getDepartmentName());
        currentDepartment.setDepartmentCode(updatedDepartment.getDepartmentCode());

        return departmentRepository.save(currentDepartment);
    }

    public String deleteDepartment(Long id){
        if(!departmentRepository.existsById(id)){
            throw new RuntimeException("Not found!");
        }
        departmentRepository.deleteById(id);
        return "Deleted Successfully!";
    }
}
