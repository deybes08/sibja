package bo.gob.bja.servicios.response;

import lombok.Data;

@Data
public class ErrorResponse {

    private String code;
    private String message;
    private String state;
}
