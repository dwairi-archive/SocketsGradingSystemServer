package dto;

import lombok.Builder;
import lombok.Data;

import java.io.Serializable;

@Data
@Builder
public class CourseSummaryDTO implements Serializable {
    private String courseNumber;
    private String courseName;
    private double average;
    private double median;
    private double highestMark;
    private double lowestMark;
}

