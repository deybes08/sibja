package bo.gob.bja.servicios.response;

import bo.gob.bja.servicios.entitiesDtos.ActividadDTO;
import java.io.Serializable;
import java.util.List;
import lombok.Data;

@Data
public class ActividadResponse extends ServicesResponse implements Serializable {

    private List<ActividadDTO> actividad;
}
