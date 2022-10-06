package bo.gob.bja.rrhhbackend.entities;

import lombok.Data;

@Data
public class ParametrosReporteFilePersonal {
    private String tipo;
    private Long idFilePersonal;
    private String usuario;
    private String imguser;
}
