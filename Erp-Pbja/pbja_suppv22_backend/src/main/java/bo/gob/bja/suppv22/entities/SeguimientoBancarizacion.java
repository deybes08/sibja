package bo.gob.bja.suppv22.entities;

import java.io.Serializable;
import java.time.LocalDate;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.PrePersist;
import javax.persistence.Table;

import lombok.Data;

@Data
@Entity
@Table(name ="seguimiento", schema = "bancarizacion")
public class SeguimientoBancarizacion  implements Serializable{

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idObservacion;
    private String observacion;
	private LocalDate fechaRegistro;
    private String usuario;
    
    @PrePersist
    public void prePersist() {
    	this.fechaRegistro = LocalDate.now();
    }

}
