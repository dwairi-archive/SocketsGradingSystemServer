package domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.io.Serializable;

@Data
@Builder
@AllArgsConstructor
public class Course implements Serializable {

    private int id;
    private String number;
    private String name;
    private Integer creditHours;

}
