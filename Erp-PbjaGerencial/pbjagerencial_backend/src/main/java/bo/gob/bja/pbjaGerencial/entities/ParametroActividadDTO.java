package bo.gob.bja.pbjaGerencial.entities;

import lombok.Data;

@Data
public class ParametroActividadDTO{
    
	private Long idDepartamento;
    private Long idActividad;
    private String fechaInicio;
    private String fechaFin;
    private String tipo;
}
