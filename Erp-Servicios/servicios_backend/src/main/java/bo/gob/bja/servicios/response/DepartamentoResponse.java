package bo.gob.bja.servicios.response;

import bo.gob.bja.servicios.entitiesDtos.DepartamentoDTO;
import java.io.Serializable;
import java.util.List;
import lombok.Data;

@Data
public class DepartamentoResponse extends ServicesResponse implements Serializable {

    private List<DepartamentoDTO> departamentos;
}
