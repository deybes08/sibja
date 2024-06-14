package bo.gob.bja.observations.entitiesSecondary;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Data;

@Data
@Entity
@Table(name = "BDBJAPagos", schema = "dbo")
public class Payments implements Serializable {
	
    private static final long serialVersionUID = 1L;

    @Id
	@Column(name = "Codigo Transferencia")
	private Long codigoTransferencia;
	@Column(name = "Codigo Unico")
	private Integer codigoUnico ;	
	@Column(name = "Tipo de Documento")
	private String tipoDocumento ;	
	@Column(name = "Codigo de Documento")
	private String codigoDocumento;	
	@Column(name = "Fecha de Nacimiento")
	private LocalDate fechaNacimiento ;	
	@Column(name = "Codigo de Observacion")
	private String codigoObservacion ;
	@Column(name = "Nombre completo beneficiario")
	private String nombreCompleto;
	@Column(name = "Codigo de Beneficiario")
	private String codigoBeneficiario;
	@Column(name = "Codigo de Control")
	private String codigoControl;
	@Column(name = "Monto")
	private Integer monto ;
	@Column(name = "Departamento")
	private String departamento;	 
	@Column(name = "Localidad")
	private String localidad ;	 
	@Column(name = "Municipio")
	private String municipio;
	@Column(name = "Entidad")
	private String entidad ;	 
	@Column(name = "Agencia")
	private String agencia ;	 
	@Column(name = "Cajero")
	private String cajero ;
	@Column(name = "Fecha de Pago")
	private LocalDate fechaPago ;
	@Column(name = "Hora de Pago")
	private LocalTime horaPago ;
	@Column(name = "Numero de transaccion")
	private Integer numeroTransaccion;
	@Column(name = "Transacción")
	private String transaccion ;
	@Column(name = "Depto")
	private String depto;
	@Column(name = "Establ")
	private String establ;
	@Column(name = "codben")
	private String codben;
}
