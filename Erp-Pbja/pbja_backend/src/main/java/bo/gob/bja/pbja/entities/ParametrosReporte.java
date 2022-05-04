package bo.gob.bja.pbja.entities;

import java.time.LocalDate;

import lombok.Data;

@Data
public class ParametrosReporte{
    
	private String gestion;
    private String mes;
    private String departamento;
    private String provincia;
    private String municipio;
    private String redSalud;
    private String centroSalud;
    private String tipo;
    private String fechaInicio;
    private String fechaFin;

}
