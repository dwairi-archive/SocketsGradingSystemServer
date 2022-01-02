package domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
public class CourseRegistration implements Serializable {

    private int id;
    private Student student;
    private Course course;
    private LocalDateTime registeredAt;
    private double grade;

}
