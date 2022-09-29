package bo.gob.bja.rrhhbackend.entities;

import lombok.Data;

@Data
public class ParametrosReporte {

    private String tipo;
    private String usuario;
    private Long departamento;
    private Long municipio;
    private Long provincia;
    private String condicionLaboral;
}
