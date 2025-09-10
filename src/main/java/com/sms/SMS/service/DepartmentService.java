package com.sms.SMS.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sms.SMS.entity.Course;
import com.sms.SMS.entity.Department;
import com.sms.SMS.entity.Student;
import com.sms.SMS.repository.DepartmentRepository;

@Service
@Transactional
public class DepartmentService {

    @Autowired
    private DepartmentRepository departmentRepo;

    
    public void addDepartment(String departmentName, String departmentHead) {
        departmentRepo.insertDepartment(departmentName, departmentHead);
    }

  
    public Department getDepartmentById(int id) {
        return departmentRepo.findDepartmentById(id);
    }

    public List<Department> getAllDepartments() {
        return departmentRepo.findAllDepartments();
    }
    
    public Department getLastInsertedDepartment() {
        return departmentRepo.findLastInsertedDepartment();
    }
    
//    public List<Course> getCoursesOfDepartment(int departmentId) {
//        return departmentRepo.findCoursesByDepartment(departmentId);
//    }
//
//    // Get all students under a department
//    public List<Student> getStudentsOfDepartment(int departmentId) {
//        return departmentRepo.findStudentsByDepartment(departmentId);
//    }

    
    public void updateDepartmentName(int id, String name) {
        departmentRepo.updateDepartmentName(id, name);
    }

    public void updateDepartmentHead(int id, String head) {
        departmentRepo.updateDepartmentHead(id, head);
    }

    
    public void deleteDepartment(int id) {
        departmentRepo.deleteDepartment(id);
    }
}
