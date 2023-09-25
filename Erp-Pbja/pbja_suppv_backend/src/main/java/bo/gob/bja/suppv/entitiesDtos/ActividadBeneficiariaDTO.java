package bo.gob.bja.suppv.entitiesDtos;

import java.io.Serializable;
import lombok.Data;

@Data
public class ActividadBeneficiariaDTO implements Serializable {

    private Long idActividadBeneficiario;
    private Long idPersona;
    private Long idActividad;
}
