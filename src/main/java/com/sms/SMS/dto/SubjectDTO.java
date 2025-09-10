// SubjectDTO.java
package com.sms.SMS.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter 
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SubjectDTO {
    private int subjectId;
    private String subjectName;
    private String faculty;
}
