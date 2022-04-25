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

@Data
@Entity
@Table(name ="verificacion", schema = "bancarizacion")
public class Verificacion implements Serializable{
	
    private static final long serialVersionUID = 1L;
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idVerificacion;
    @Column(length = 40)
    private String extractoBancario;
    @Column(length = 40)
    private String cartaSolicitud;
    private Long nroCuentaInformatico;
    private Long nroCuentaEstadistico;
    @Column(length = 25)
    private String usuarioInformatico;
    @Column(length = 25)
    private String usuarioEstadistico;
    @Column(length = 25)
    private String usuarioUpate;
    @Column(length = 15)
    private String departamento;
    private Boolean verificado;
    private Boolean observado;
    
	@JsonIgnoreProperties(value = {"verificacion","hibernateLazyInitializer", "handler"},allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idCuentaBancaria")
    private CuentaBancaria cuentaBancaria;
    
	@JsonIgnoreProperties({ "hibernateLazyInitializer", "handler" })
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "idTipoCuenta")
    private TipoCuenta tipoCuenta;
	
	@JsonIgnoreProperties(value = { "hibernateLazyInitializer", "handler" })
	@OneToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	@JoinColumn(name = "idVerificacion")
	private List<Seguimiento> seguimientos;
 }
