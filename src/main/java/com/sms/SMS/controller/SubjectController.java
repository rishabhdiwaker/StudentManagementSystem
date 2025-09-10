package com.sms.SMS.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.sms.SMS.entity.Subject;
import com.sms.SMS.service.SubjectService;

@RestController
@RequestMapping("/subjects")
public class SubjectController {

    @Autowired
    private SubjectService subjectService;

    @PostMapping("/add")
    public ResponseEntity<Subject> addSubject(@RequestBody Subject subject) {
        subjectService.addSubject(subject.getSubjectName(), subject.getFaculty());
        Subject savedSubject = subjectService.getLastInsertedSubject();
        return ResponseEntity.ok(savedSubject);

    }

    @GetMapping("/{id}")
    public ResponseEntity<Subject> getSubjectById(@PathVariable int id) {
        return ResponseEntity.ok(subjectService.getSubjectById(id));
    }

    @GetMapping("/all")
    public ResponseEntity<List<Subject>> getAllSubjects() {
        return ResponseEntity.ok(subjectService.getAllSubjects());
    }

    @PutMapping("/update")
    public ResponseEntity<Subject> updateSubject(@RequestBody Subject subject) {
        subjectService.updateSubjectName(subject.getSubjectId(), subject.getSubjectName());
        subjectService.updateSubjectFaculty(subject.getSubjectId(), subject.getFaculty());
        return ResponseEntity.ok(subject);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Subject> deleteSubject(@PathVariable int id) {
        Subject subject = subjectService.getSubjectById(id);
        subjectService.deleteSubject(id);
        return ResponseEntity.ok(subject);
    }
}
