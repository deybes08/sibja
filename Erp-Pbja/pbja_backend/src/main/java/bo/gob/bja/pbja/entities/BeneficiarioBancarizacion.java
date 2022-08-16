package bo.gob.bja.pbja.entities;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinTable;
import javax.persistence.OneToMany;
import javax.persistence.PrePersist;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;

//@Data
//@Entity
//@Table(name ="beneficiario", schema = "bancarizacion")
public class BeneficiarioBancarizacion{/* implements Serializable{

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long idbeneficiario;
    @Column(length = 30)
	private String primerNombre;
    @Column(length = 30)
	private String segundoNombre;
    @Column(length = 30)
    private String tercerNombre;
    @Column(length = 30)
    private String primerApellido;
    @Column(length = 30)
    private String segundoApellido;
    @Column(length = 30)
	private String tercerApellido;
    @Column(length = 80)
	private String nombreCompleto;
    @Column(length = 15)
	private String documentoIdentidad;
    @Column(length = 50)
	private String correoElectronico;
	private LocalDate fechaNacimiento;
	private Integer celular;
	private Long cuentaBanco;
    @Column(length = 40)
	private String extractoBancario;
    @Column(length = 40)
	private String cartaSolicitud;
	private Long cuentaBancoInformatico;
	private Long cuentaBancoEstadistico;
	private Boolean verificado;
    @Column(length = 30)
	private String usuarioInformatico;
    @Column(length = 30)
	private String usuarioEstadistico;
	private Integer tipoCuenta;
	private Long id;
	private Long codigoUnico;
    @Column(length = 30)
	private String usuarioUpdate;
    @Column(length = 15)
	private String departamento;
    @Column(length = 150)
	private Boolean observado;
	
	@JsonIgnoreProperties(value = {"hibernateLazyInitializer", "handler"}, allowSetters = true)
    @OneToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	@JoinTable(schema = "bancarizacion" )
    private List<SeguimientoBancarizacion> seguimientos;
	
    @PrePersist
    public void prePersist() {
    	this.observado = Boolean.FALSE;
    }
	*/
}
