package com.sms.SMS.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.sms.SMS.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Integer> {
	
	@Modifying
    @Query(value = "INSERT INTO student(name, roll_no) VALUES(:name, :rollNo)", nativeQuery = true)
    void insertStudent(@Param("name") String name, @Param("rollNo") int rollNo);

    @Query(value = "SELECT * FROM student WHERE student_id = :id", nativeQuery = true)
    Student findStudentById(@Param("id") int id);
    
    @Query(value = "SELECT * FROM student ORDER BY student_id DESC LIMIT 1", nativeQuery = true)
    Student findLastInsertedStudent();

    @Query(value = "SELECT * FROM student", nativeQuery = true)
    List<Student> getAllStudents();

    @Modifying
    @Query(value = "UPDATE student SET name = :name WHERE student_id = :id", nativeQuery = true)
    void updateStudentName(@Param("id") int id, @Param("name") String name);

    @Modifying
    @Query(value = "DELETE FROM student WHERE student_id = :id", nativeQuery = true)
    void deleteStudent(@Param("id") int id);

}
