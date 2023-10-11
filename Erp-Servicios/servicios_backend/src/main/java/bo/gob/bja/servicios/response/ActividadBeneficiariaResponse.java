package bo.gob.bja.servicios.response;

import bo.gob.bja.servicios.entitiesDtos.ActividadBeneficiariaDTO;
import java.io.Serializable;
import java.util.List;
import lombok.Data;

@Data
public class ActividadBeneficiariaResponse extends ServicesResponse implements Serializable {

    private List<ActividadBeneficiariaDTO> actividadBeneficiara;
}
