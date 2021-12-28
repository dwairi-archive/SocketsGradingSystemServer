package dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.io.Serializable;

@Data
@Builder
@AllArgsConstructor
public class CourseStatisticsDTO implements Serializable {
    private String number;
    private String name;
    private double gradesAvg;
    private double median;
    private double highestMark;
    private double lowestMark;
}

