package com.sms.SMS.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sms.SMS.entity.Student;
import com.sms.SMS.repository.StudentRepository;

@Service
@Transactional
public class StudentService {

    @Autowired
    private StudentRepository studentRepo;

    
    public void addStudent(String name, int rollNo) {
        studentRepo.insertStudent(name, rollNo);
    }
    
    public Student getLastInsertedStudent() {
        return studentRepo.findLastInsertedStudent();
    }

   
    public Student getStudentById(int id) {
        return studentRepo.findStudentById(id);
    }

    public List<Student> getAllStudents() {
        return studentRepo.getAllStudents();
    }

   
    public void updateStudentName(int id, String name) {
        studentRepo.updateStudentName(id, name);
    }

    
    public void deleteStudent(int id) {
        studentRepo.deleteStudent(id);
    }
}
