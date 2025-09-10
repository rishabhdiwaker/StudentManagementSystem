package com.sms.SMS.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.sms.SMS.entity.Course;
import com.sms.SMS.entity.Subject;

public interface SubjectRepository extends JpaRepository<Subject, Integer>{
	
	
	@Modifying
    @Query(value = "INSERT INTO subject(subject_name, faculty) VALUES(:subjectName, :faculty)", nativeQuery = true)
    void insertSubject(@Param("subjectName") String subjectName, @Param("faculty") String faculty);

    @Query(value = "SELECT * FROM subject WHERE subject_id = :id", nativeQuery = true)
    Subject findSubjectById(@Param("id") int id);

    @Query(value = "SELECT * FROM subject ORDER BY subject_id DESC LIMIT 1", nativeQuery = true)
    Subject findLastInsertedSubject();

    
    @Query(value = "SELECT * FROM subject", nativeQuery = true)
    List<Subject> getAllSubjects();

    @Modifying
    @Query(value = "UPDATE subject SET subject_name = :subjectName WHERE subject_id = :id", nativeQuery = true)
    void updateSubjectName(@Param("id") int id, @Param("subjectName") String subjectName);

    @Modifying
    @Query(value = "UPDATE subject SET faculty = :faculty WHERE subject_id = :id", nativeQuery = true)
    void updateSubjectFaculty(@Param("id") int id, @Param("faculty") String faculty);

    @Modifying
    @Query(value = "DELETE FROM subject WHERE subject_id = :id", nativeQuery = true)
    void deleteSubject(@Param("id") int id);


}
