package bo.gob.pbja.bancarizacion.entities;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.PrePersist;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;

@Data
@Entity
@Table(name ="beneficiario", schema = "bancarizacion")
public class Beneficiario implements Serializable{

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long idbeneficiario;
	private String primerNombre;
	private String segundoNombre;
	private String tercerNombre;
	private String primerApellido;
	private String segundoApellido;
	private String tercerApellido; 
	private String nombreCompleto;
	private String documentoIdentidad;
	private String correoElectronico;
	private LocalDate fechaNacimiento;
	private Integer celular; 
	private Long cuentaBanco;
	private String extractoBancario;
	private String cartaSolicitud;
	private Long cuentaBancoInformatico;
	private Long cuentaBancoEstadistico;
	private Boolean verificado;
	private String usuarioInformatico;
	private String usuarioEstadistico;
	private String tipoCuenta;
	private Long id;
	private Long codigoUnico;
	private String usuarioUpdate;
	private String departamento;
	private Boolean observado;
	
	@JsonIgnoreProperties(value = {"hibernateLazyInitializer", "handler"}, allowSetters = true)
    @OneToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<Seguimiento> seguimientos;
	
    @PrePersist
    public void prePersist() {
    	this.observado = Boolean.FALSE;
    }
	
}
