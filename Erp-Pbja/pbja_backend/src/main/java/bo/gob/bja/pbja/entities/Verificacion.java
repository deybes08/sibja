package bo.gob.bja.pbja.entities;

import java.io.Serializable;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;

//@Data
//@Entity
//@Table(name ="verificacion", schema = "bancarizacion")
public class Verificacion{/* implements Serializable{
	
    private static final long serialVersionUID = 1L;
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_verificacion")
    private Long idVerificacion;
    @Column(name = "extracto_bancario", length = 40)
    private String extractoBancario;
    @Column(name = "carta_solicitud", length = 40)
    private String cartaSolicitud;
    @Column(name = "nro_cuenta_informatico")
    private Long nroCuentaInformatico;
    @Column(name = "nro_cuenta_estadistico")
    private Long nroCuentaEstadistico;
    @Column(name = "usuario_informatico", length = 25)
    private String usuarioInformatico;
    @Column(name = "usuario_estadistico", length = 25)
    private String usuarioEstadistico;
    @Column(name = "usuario_update", length = 25)
    private String usuarioUpdate;
    @Column(length = 15)
    private String departamento;
    private Boolean verificado;
    private Boolean observado;
    
	@JsonIgnoreProperties(value = {"verificacion","hibernateLazyInitializer", "handler"},allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_cuenta_bancaria")
    private CuentaBancaria cuentaBancaria;
    
	@JsonIgnoreProperties({ "hibernateLazyInitializer", "handler" })
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "id_tipo_cuenta")
    private TipoCuenta tipoCuenta;
	
	@JsonIgnoreProperties(value = { "hibernateLazyInitializer", "handler" })
	@OneToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	@JoinColumn(name = "id_verificacion")
	private List<Seguimiento> seguimientos;
*/
 }
