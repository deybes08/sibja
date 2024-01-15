package bo.gob.bja.servicios.entitiesDtos;

import java.io.Serializable;
import lombok.Data;

@Data
public class DepartamentoDTO implements Serializable {

    private Long idDepartamento;
    private String descripcion;
    private String codigo;
}
