package dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.io.Serializable;

@Data
@AllArgsConstructor
public class StudentCourseDTO implements Serializable {
    private String courseNumber;
    private String courseName;
    private double grade;
}
