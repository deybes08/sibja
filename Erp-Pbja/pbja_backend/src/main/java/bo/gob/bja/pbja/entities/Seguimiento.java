package bo.gob.bja.pbja.entities;

import java.io.Serializable;
import java.time.LocalDateTime;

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
//@Table(name ="seguimiento", schema = "bancarizacion")
public class Seguimiento{/* implements Serializable{
	
	 private static final long serialVersionUID = 1L;

	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Integer idSeguimiento;
		private LocalDateTime fechaRegistro;
	    @Column(length = 150)
	    private String descripcion;
	    @Column(length = 25)
	    private String usuario;
	    
	    @PrePersist
	    public void prePersist() {
	    	this.fechaRegistro = LocalDateTime.now();
	    }
*/
}
