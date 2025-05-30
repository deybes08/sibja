package bo.gob.bja.suppv.entities;

import lombok.Data;

@Data
public class ParametroReporteHistorico {

    private String fechaInicio;
    private String fechaFin;
    private Long departamento;
    private Long puntoDistribucion;
    private String usuario;
    private String tipoReporte;
}
