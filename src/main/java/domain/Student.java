package domain;

import lombok.Builder;
import lombok.Data;

import java.io.Serializable;

@Builder
@Data
public class Student implements Serializable {

    private int id;
    private String number;
    private String firstname;
    private String lastname;
    private String email;
    private String major;
    private String password;
    private int level;

}
