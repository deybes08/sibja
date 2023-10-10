package bo.gob.bja.servicios.response;

import bo.gob.bja.servicios.entitiesDtos.MunicipioDTO;
import java.io.Serializable;
import java.util.List;
import lombok.Data;

@Data
public class MunicipioResponse extends ServicesResponse implements Serializable {

    private List<MunicipioDTO> municipios;
}
