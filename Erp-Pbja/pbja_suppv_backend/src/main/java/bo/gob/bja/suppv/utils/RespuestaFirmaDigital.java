package bo.gob.bja.suppv.utils;

import lombok.Data;
import springfox.documentation.spring.web.json.Json;

@Data
public class RespuestaFirmaDigital {

    private String mensaje;
    private Integer codigo;
    private Json Datos;
}
