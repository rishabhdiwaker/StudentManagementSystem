package com.sms.SMS.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sms.SMS.entity.Subject;
import com.sms.SMS.repository.SubjectRepository;

@Service
@Transactional
public class SubjectService {

    @Autowired
    private SubjectRepository subjectRepo;

    
    public void addSubject(String subjectName, String faculty) {
        subjectRepo.insertSubject(subjectName, faculty);
    }

    
    public Subject getSubjectById(int id) {
        return subjectRepo.findSubjectById(id);
    }
    
    public Subject getLastInsertedSubject() {
        return subjectRepo.findLastInsertedSubject();
    }


    public List<Subject> getAllSubjects() {
        return subjectRepo.getAllSubjects();
    }

    
    public void updateSubjectName(int id, String name) {
        subjectRepo.updateSubjectName(id, name);
    }

    public void updateSubjectFaculty(int id, String faculty) {
        subjectRepo.updateSubjectFaculty(id, faculty);
    }

    
    public void deleteSubject(int id) {
        subjectRepo.deleteSubject(id);
    }
}
