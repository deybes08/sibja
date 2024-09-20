package bo.gob.bja.suppv.entities;

import lombok.Data;
import java.util.List;

@Data
public class ParametrosReporte{
    
	private String gestion;
    private String mes;
    private String departamento;
    private String provincia;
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

    private List<Integer> puntoSedem;
    private String orderByField;


}
