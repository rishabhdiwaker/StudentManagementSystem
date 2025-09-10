package com.sms.SMS.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.sms.SMS.entity.Department;
import com.sms.SMS.service.DepartmentService;

@RestController
@RequestMapping("/departments")
public class DepartmentController {

    @Autowired
    private DepartmentService departmentService;

    @PostMapping("/add")
    public ResponseEntity<Department> addDepartment(@RequestBody Department department) {
        departmentService.addDepartment(department.getDepartmentName(), department.getDepartmentHead());
        Department savedDepartment = departmentService.getLastInsertedDepartment();
        return ResponseEntity.ok(savedDepartment);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Department> getDepartmentById(@PathVariable int id) {
        return ResponseEntity.ok(departmentService.getDepartmentById(id));
    }

    @GetMapping("/all")
    public ResponseEntity<List<Department>> getAllDepartments() {
        return ResponseEntity.ok(departmentService.getAllDepartments());
    }

    @PutMapping("/update")
    public ResponseEntity<Department> updateDepartment(@RequestBody Department department) {
        departmentService.updateDepartmentName(department.getDepartmentId(), department.getDepartmentName());
        departmentService.updateDepartmentHead(department.getDepartmentId(), department.getDepartmentHead());
        return ResponseEntity.ok(department);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Department> deleteDepartment(@PathVariable int id) {
        Department department = departmentService.getDepartmentById(id);
        departmentService.deleteDepartment(id);
        return ResponseEntity.ok(department);
    }
}
