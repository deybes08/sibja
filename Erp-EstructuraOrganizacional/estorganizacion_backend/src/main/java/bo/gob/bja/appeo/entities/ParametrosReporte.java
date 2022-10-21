package bo.gob.bja.appeo.entities;

import lombok.Data;

@Data
public class ParametrosReporte {

    private Long idOrganigrama;
    private Long idUnidadOrganizacional;
    private String usuario;
    private String tipo;

}
