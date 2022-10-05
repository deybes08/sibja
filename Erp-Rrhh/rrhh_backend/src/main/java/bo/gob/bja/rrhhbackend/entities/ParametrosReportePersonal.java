package bo.gob.bja.rrhhbackend.entities;

import lombok.Data;

@Data
public class ParametrosReportePersonal {

    private String tipo;
    private String usuario;
    private Long iduo;
    private Long idInfraestructura;
    
    private String unidadOrganizacional;
    private String condicionLaboral;
}
