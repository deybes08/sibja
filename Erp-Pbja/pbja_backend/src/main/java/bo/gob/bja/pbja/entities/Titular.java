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
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;

@Data
@Entity
@Table(name ="titular", schema = "nucleo_bono")
public class Titular implements Serializable{

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idtitular")
    private Long idTitular;
    
	@JsonIgnoreProperties({ "hibernateLazyInitializer", "handler" })
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "idpersona")
    private Beneficiario beneficiario;
	
    /*@JsonIgnoreProperties(value = {"titular","hibernateLazyInitializer", "handler"},allowSetters = true)
    @OneToOne(mappedBy = "titular", cascade = CascadeType.ALL)
    private CuentaBancaria cuentaBancaria;*/
	
}
