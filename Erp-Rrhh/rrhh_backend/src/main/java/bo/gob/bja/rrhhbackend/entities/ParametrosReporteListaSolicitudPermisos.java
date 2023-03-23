package bo.gob.bja.rrhhbackend.entities;

import lombok.Data;

@Data
public class ParametrosReporteListaSolicitudPermisos {

    private String estado;
    private String fecha_inicio;
    private String fecha_fin;
    private String tipo;
    private String usuario;

}
