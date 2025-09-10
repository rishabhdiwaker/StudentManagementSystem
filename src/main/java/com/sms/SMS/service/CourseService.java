package com.sms.SMS.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sms.SMS.entity.Course;
import com.sms.SMS.entity.Student;
import com.sms.SMS.repository.CourseRepository;

@Service
@Transactional
public class CourseService {

    @Autowired
    private CourseRepository courseRepo;

    public void addCourse(String courseName, String courseCoordinator) {
        courseRepo.insertCourse(courseName, courseCoordinator);
    }

    
    public Course getCourseById(int id) {
        return courseRepo.findCourseById(id);
    }
    
    public Course getLastInsertedCourse() {
        return courseRepo.findLastInsertedCourse();
    }

    public List<Course> getAllCourses() {
        return courseRepo.getAllCourses();
    }
    
//    public List<Student> getStudentsOfCourse(int courseId) {
//        return courseRepo.findStudentsByCourse(courseId);
//    }

    public void updateCourseName(int id, String courseName) {
        courseRepo.updateCourseName(id, courseName);
    }

    public void updateCourseCoordinator(int id, String courseCoordinator) {
        courseRepo.updateCourseCoordinator(id, courseCoordinator);
    }

    public void deleteCourse(int id) {
        courseRepo.deleteCourse(id);
    }
}
