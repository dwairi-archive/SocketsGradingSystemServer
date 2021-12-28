package dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.io.Serializable;

@Data
@AllArgsConstructor
public class Response implements Serializable {

    private final boolean error;
    private final String ErrorMsg;
    private final Object payload;

}
