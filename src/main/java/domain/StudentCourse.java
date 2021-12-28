package domain;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.io.Serializable;

@Data
@AllArgsConstructor
public class StudentCourse implements Serializable {

    private Student student;
    private Course course;
    private double grade;

}
