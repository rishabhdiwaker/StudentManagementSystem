// DepartmentDTO.java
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
public class DepartmentDTO {
    private int departmentId;
    private String departmentName;
    private String departmentHead;
    private List<CourseDTO> courses;   
    private List<StudentDTO> students; 
}
