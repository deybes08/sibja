package bo.gob.bja.rrhhbackend.entities;

import lombok.Data;

@Data

public class ParametroReporteOficina {
    private String tipo;
    private String usuario;
    private Long idPiso;
    private Long idInfraestructura;
}
