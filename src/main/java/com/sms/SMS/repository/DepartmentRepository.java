package com.sms.SMS.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.sms.SMS.entity.Course;
import com.sms.SMS.entity.Department;
import com.sms.SMS.entity.Student;

public interface DepartmentRepository extends JpaRepository<Department, Integer>{
	
	@Modifying
    @Query(value = "INSERT INTO department(department_name, department_head) VALUES(:departmentName, :departmentHead)", nativeQuery = true)
    void insertDepartment(@Param("departmentName") String departmentName, @Param("departmentHead") String departmentHead);

    @Query(value = "SELECT * FROM department WHERE department_id = :id", nativeQuery = true)
    Department findDepartmentById(@Param("id") int id);

    @Query(value = "SELECT * FROM department", nativeQuery = true)
    List<Department> findAllDepartments();
    
    
    @Query(value = "SELECT * FROM department ORDER BY department_id DESC LIMIT 1", nativeQuery = true)
    Department findLastInsertedDepartment();
    
//    @Query(value = "SELECT * FROM course WHERE department_id = :deptId", nativeQuery = true)
//    List<Course> findCoursesByDepartment(@Param("deptId") int deptId);
//
//    // Find students by department
//    @Query(value = "SELECT * FROM student WHERE department_id = :deptId", nativeQuery = true)
//    List<Student> findStudentsByDepartment(@Param("deptId") int deptId);

    @Modifying
    @Query(value = "UPDATE department SET department_name = :name WHERE department_id = :id", nativeQuery = true)
    void updateDepartmentName(@Param("id") int id, @Param("name") String name);

    @Modifying
    @Query(value = "UPDATE department SET department_head = :departmentHead WHERE department_id = :id", nativeQuery = true)
    void updateDepartmentHead(@Param("id") int id, @Param("departmentHead") String departmentHead);

    @Modifying
    @Query(value = "DELETE FROM department WHERE department_id = :id", nativeQuery = true)
    void deleteDepartment(@Param("id") int id);

}
