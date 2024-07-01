package bo.gob.bja.observations.entitiesSecondary;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Data;

@Data
@Entity
@Table(name = "PBTITULAR", schema = "dbo")
public class Holder implements Serializable{

	private static final long serialVersionUID = 1L;
	
	@Id
	@Column(name = "CodigoUnico")
	private Integer codigoUnico;	 
	@Column(name = "Municipio")
	private Integer municipio;	 
	@Column(name = "PrimerApellido")
	private String primerApellido;	 
	@Column(name = "SegundoApellido")
	private String segundoApellido;	 
	@Column(name = "TercerApellido")
	private String TercerApellido;	 
	@Column(name = "Nombres")
	private String nombres;	
	@Column(name = "TipoDocumento")
	private String tipoDocumento;	 
	@Column(name = "CodigoDocumento")
	private String codigoDocumento;	
	@Column(name = "ExtencionDocumento")
	private Integer extencionDocumento;	
	@Column(name = "FechaNacimiento")
	private String fechaNacimiento;	
	@Column(name = "Sexo")
	private String sexo;
	@Column(name = "Celular")
	private Integer celular;
	@Column(name = "CodigoObservacion")
	private String codigoObservacion;	 
	@Column(name = "Mensaje")
	private String mensaje;	 
	@Column(name = "Transaccion")
	private String transaccion;
	@Column(name = "Campo00")
	private Integer campo00;
	@Column(name = "Campo01")
	private Integer campo01;
	@Column(name = "Campo02")
	private Integer campo02;

}
