package bo.gob.bja.rrhhbackend.entities;

import lombok.Data;

@Data
public class ParametrosReportePersonal {

    private String tipo;
    private String usuario;
    private Long iduo;
    private String unidadOrganizacional;
    private String condicionLaboral;
}
