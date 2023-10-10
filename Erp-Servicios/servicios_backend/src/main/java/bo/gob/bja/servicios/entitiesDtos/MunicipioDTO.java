package bo.gob.bja.servicios.entitiesDtos;

import java.io.Serializable;
import lombok.Data;

@Data
public class MunicipioDTO implements Serializable {

    private Long idMunicipio;
    private Long idDepartamento;
    private String descripcion;
    private String codigo;
    private Long idProvincia;
    private String provincia;
}
