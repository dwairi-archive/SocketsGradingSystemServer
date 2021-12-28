package domain;

import lombok.Builder;
import lombok.Data;

import java.io.Serializable;

@Builder
@Data
public class Student implements Serializable {

    private String id;
    private String firstname;
    private String lastname;
    private String password;

}
