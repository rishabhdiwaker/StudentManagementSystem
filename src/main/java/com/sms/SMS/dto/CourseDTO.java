// CourseDTO.java
package com.sms.SMS.dto;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter 
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CourseDTO {
    private int courseId;
    private String courseName;
    private String courseCoordinator;
    private List<StudentDTO> students; // Nested students
}
