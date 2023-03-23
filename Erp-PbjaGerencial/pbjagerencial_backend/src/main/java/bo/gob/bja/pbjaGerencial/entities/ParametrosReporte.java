package bo.gob.bja.pbjaGerencial.entities;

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
    private String usuario;
    private String medico;
    private Integer idactivacion;
    private String obsBeneficiario;
    private String obsTitular;    
    private String tipoActivacion;
    private String activacion;

}
