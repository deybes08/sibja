package bo.gob.bja.migrador.entitiesDtos;

import java.io.Serializable;
import java.time.LocalDate;

import javax.persistence.Column;
import javax.persistence.Id;

import lombok.Data;

@Data
public class DetalleFormularioSuppvDTO implements Serializable{

	private static final long serialVersionUID = 1L;
	
	@Id
	private Long idSuppv;	
	@Column(name = "NroFormulario")
	private Long nroFormulario;
	private String beneficiario;
	@Column(name = "NroEmbarazo")
	private Integer nroEmbarazo;
	@Column(name = "FUM")
	private LocalDate fum;
	private Long idestablecimiento;	
	private String centroSalud;
	private String codigoCentroSalud;
	private Long iddepartamento;	
	private String departamento;
	private Long idprovincia;
	private String provincia;
	private Long idmunicipio;	
	private String municipio;
	private String medico;
	private LocalDate paquete1;
	private LocalDate paquete2;	
	private LocalDate paquete3;	
	private LocalDate paquete4;
	private String transferido;
	private String verificado;
	private String codigoDepartamento;
	private String codigoProvincia;
	private String codigoMunicipio;
	
}
