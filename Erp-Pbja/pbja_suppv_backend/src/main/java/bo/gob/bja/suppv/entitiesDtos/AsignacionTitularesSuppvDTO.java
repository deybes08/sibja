package bo.gob.bja.suppv.entitiesDtos;

import java.io.Serializable;
import lombok.Data;

@Data
public class AsignacionTitularesSuppvDTO implements Serializable {

    private Long id_titular;
    private Long id_subsidio;
    private Boolean estado_registro;
    private String nombres;
    private String primer_apellido;
    private String segundo_apellido;

}
