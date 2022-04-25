package bo.gob.bja.pbja.entities;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;

@Data
@Entity
@Table(name ="cuentaBancaria", schema = "bancarizacion")
public class CuentaBancaria implements Serializable{
	
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idCuentaBancaria;
    private Long numeroCuenta;
    //private Titular titular;
    private Boolean estado;
    
    @JsonIgnoreProperties(value = {"cuentaBancaria","hibernateLazyInitializer", "handler"},allowSetters = true)
    @OneToOne(mappedBy = "cuentaBancaria", cascade = CascadeType.ALL)
    private Verificacion verificacion;
    

}
