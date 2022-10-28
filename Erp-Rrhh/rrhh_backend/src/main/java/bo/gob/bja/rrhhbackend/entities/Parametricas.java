package bo.gob.bja.rrhhbackend.entities;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.PrePersist;
import javax.persistence.Table;

import lombok.Data;

@Entity
@Table(name ="parametricas", schema = "rrhh")
@Data
@Inheritance(strategy = InheritanceType.JOINED)
public class Parametricas implements Serializable{
    
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_parametrica")
    private Long idParametrica;
    @Column(nullable = false, length = 10)
    private String abreviatura;
    @Column(nullable = false, length = 50)
    private String descripcion;
    private Boolean estado;

    @PrePersist
    public void prePersist() {
        estado = true;
    }
}
