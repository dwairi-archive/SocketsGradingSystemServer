package dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.io.Serializable;

@Data
@Builder
@AllArgsConstructor
public class CourseRegistrationDTO implements Serializable {
    private String studentFirstname;
    private String studentLastname;
    private String studentNumber;
    private String courseNumber;
    private String courseName;
    private double grade;
}
