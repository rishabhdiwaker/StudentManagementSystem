package com.sms.SMS.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.sms.SMS.entity.Course;
import com.sms.SMS.entity.Department;
import com.sms.SMS.entity.Student;
import com.sms.SMS.entity.Subject;

public interface CourseRepository extends JpaRepository<Course, Integer> {
	
	@Modifying
    @Query(value = "INSERT INTO course(course_name, course_coradinator) VALUES(:courseName, :courseCoordinator)", nativeQuery = true)
    void insertCourse(@Param("courseName") String courseName, @Param("courseCoordinator") String courseCoordinator);

    @Query(value = "SELECT * FROM course WHERE course_id = :id", nativeQuery = true)
    Course findCourseById(@Param("id") int id);
    
    @Query(value = "SELECT * FROM course ORDER BY course_id DESC LIMIT 1", nativeQuery = true)
    Course findLastInsertedCourse();

    @Query(value = "SELECT * FROM course", nativeQuery = true)
    List<Course> getAllCourses();
    
// // Count students in a course
//    @Query(value = "SELECT COUNT(*) FROM student WHERE course_id = :courseId", nativeQuery = true)
//    int countStudentsInCourse(@Param("courseId") int courseId);
//
//    // Get students of a course
//    @Query(value = "SELECT * FROM student WHERE course_id = :courseId", nativeQuery = true)
//    List<Student> findStudentsByCourse(@Param("courseId") int courseId);

    @Modifying
    @Query(value = "UPDATE course SET course_name = :courseName WHERE course_id = :id", nativeQuery = true)
    void updateCourseName(@Param("id") int id, @Param("courseName") String courseName);

    @Modifying
    @Query(value = "UPDATE course SET course_coordinator = :courseCoordinator WHERE course_id = :id", nativeQuery = true)
    void updateCourseCoordinator(@Param("id") int id, @Param("courseCoordinator") String courseCoordinator);

    @Modifying
    @Query(value = "DELETE FROM course WHERE course_id = :id", nativeQuery = true)
    void deleteCourse(@Param("id") int id);

}
