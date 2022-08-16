package bo.gob.bja.pbja.entities;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.PrePersist;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;

//@Data
//@Entity
//@Table(name ="tipoCuenta", schema = "bancarizacion")
public class TipoCuenta{/* implements Serializable{
    
	private static final long serialVersionUID = 1L;

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_tipo_cuenta")
    private Integer idTipoCuenta;
    @Column(name="codigo_beneficiario", length = 150)
    private String descripcionTipoCuenta;
    private Boolean estado;
    
	@JsonIgnoreProperties({ "hibernateLazyInitializer", "handler" })
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "id_entidad_bancaria")
    private EntidadBancaria entidadBancaria;
    
    @PrePersist
    public void prePersist() {
    	this.estado = Boolean.TRUE;
    }
*/
}
