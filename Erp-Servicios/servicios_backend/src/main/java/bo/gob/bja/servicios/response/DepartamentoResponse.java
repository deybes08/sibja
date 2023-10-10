package bo.gob.bja.servicios.response;

import java.io.Serializable;
import lombok.Data;

@Data
public class DepartamentoResponse extends ErrorResponse implements Serializable {

    private Long idDepartamento;
    private String descripcion;
    private String codigo;
}
