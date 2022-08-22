package bo.gob.bja.pbja.entities;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.PrePersist;
import javax.persistence.Table;

import lombok.Data;

//@Data
//@Entity
//@Table(name ="entidadBancaria", schema = "bancarizacion")
public class EntidadBancaria{/* implements Serializable{
	
	private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_entidad_bancaria")
    private Integer idEntidadBancaria;
    @Column(length = 150)
    private String descripcion;
    @Column(name = "tipo_entidad_bancaria", length = 25)
    private String tipoEntidadBancaria;
    private Boolean estado;
	
    @PrePersist
    public void prePersist() {
    	this.estado = Boolean.TRUE;
    }
*/
}
