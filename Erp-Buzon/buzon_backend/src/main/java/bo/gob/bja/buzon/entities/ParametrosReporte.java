package bo.gob.bja.buzon.entities;

import lombok.Data;

@Data
public class ParametrosReporte {
  
    private String lugarReclamo;
    private String tipo;
    private String fechaInicio;
    private String fechaFin;
    private String usuario;
    private int id_departamento;
}
