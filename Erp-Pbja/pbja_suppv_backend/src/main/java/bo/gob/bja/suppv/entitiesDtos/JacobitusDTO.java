package bo.gob.bja.suppv.entitiesDtos;

import bo.gob.bja.suppv.entities.Inscripcion;
import lombok.Data;

@Data
public class JacobitusDTO extends Inscripcion {

    private Long idPaquetehabilitado;
    private String pdf;
}
