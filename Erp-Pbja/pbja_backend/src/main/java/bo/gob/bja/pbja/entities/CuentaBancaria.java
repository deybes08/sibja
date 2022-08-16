package bo.gob.bja.pbja.entities;

import java.io.Serializable;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;

//@Data
//@Entity
//@Table(name ="cuentaBancaria", schema = "bancarizacion")
public class CuentaBancaria{/* implements Serializable{
	
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_cuenta_bancaria")
    private Long idCuentaBancaria;
    @Column(name = "numero_cuenta")
    private Long numeroCuenta;
    private Boolean estado;
    
	@JsonIgnoreProperties(value = {"cuentaBancaria","hibernateLazyInitializer", "handler"},allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_titular")
    private Titular titular;
    
    @JsonIgnoreProperties(value = {"cuentaBancaria","hibernateLazyInitializer", "handler"},allowSetters = true)
    @OneToOne(mappedBy = "cuentaBancaria", cascade = CascadeType.ALL)
    private Verificacion verificacion;
    
*/
}
