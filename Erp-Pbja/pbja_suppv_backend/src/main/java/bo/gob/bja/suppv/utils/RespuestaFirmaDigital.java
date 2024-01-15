package bo.gob.bja.suppv.utils;

import lombok.Data;

@Data
public class RespuestaFirmaDigital {

    private String mensaje;
    private Integer codigo;
    private RespuestaDatos datos;
}
