package bo.gob.bja.suppv.utils;

import bo.gob.bja.suppv.entities.PaqueteHabilitado;
import lombok.Data;

@Data
public class RespuestaPaqueteDetalle {
    private String mensaje;
    private Integer codigo;
    private PaqueteHabilitado paqueteHabilitado;
}
