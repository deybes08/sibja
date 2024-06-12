package bo.gob.bja.pbjaGerencial.entities;

import java.util.List;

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
    
    private List<Integer> dyear;
    private List<Integer> dmonth;
    private List<String> dbrigade;
    private List<String> dpackageStatus;
    private List<String> ddepartament;
    private List<String> dmunicipality;
    private List<String> dhealthNetwork;
    private List<String> dhealthSector;
    private List<String> dhealthLevel;
    private List<String> dhealthCenter;
    private Integer dtypeReport;
}
