package com.sms.SMS.entity;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "course")
public class Course {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int courseId;
	private String courseName;
	private String courseCoordinator;

	@OneToMany
	@JoinColumn(name = "course_id")
	private List<Student> students;

	@OneToMany
	@JoinColumn(name = "course_id") 
	private List<Subject> subjects;

	public int getCourseId() {
		return courseId;
	}

	public void setCourseId(int courseId) {
		this.courseId = courseId;
	}

	public String getCourseName() {
		return courseName;
	}

	public void setCourseName(String courseName) {
		this.courseName = courseName;
	}

	public String getCourseCoordinator() {
		return courseCoordinator;
	}

	public void setCourseCoordinator(String courseCoordinator) {
		this.courseCoordinator = courseCoordinator;
	}

	public Course() {
	}

	public Course(int courseId, String courseName, String courseCoordinator) {
		this.courseId = courseId;
		this.courseName = courseName;
		this.courseCoordinator = courseCoordinator;
	}
	
	
	
	
	
	

}
