package bo.gob.presidencia.ssoserver.entities;

import java.io.Serializable;
import java.time.LocalDate;

import javax.persistence.Column;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.PrePersist;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.Entity;

import lombok.Data;

@Entity
@Table(name ="rol", schema = "seguridad")
@Data
public class Rol implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idrol;
    
    @Column(length = 100)
    private String rol;
    private LocalDate fecharegistro;
    @Column(length = 225)
    private String descripcion;
    private Boolean estado;
  
    @PrePersist
    public void prePersist() {
        fecharegistro = LocalDate.now();
    }
}
