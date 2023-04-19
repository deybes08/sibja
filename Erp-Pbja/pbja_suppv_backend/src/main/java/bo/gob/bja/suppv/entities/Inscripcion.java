package bo.gob.bja.suppv.entities;

import java.io.Serializable;
import java.time.LocalDate;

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

@Data
@Entity
@Table(name = "inscripcion", schema = "nucleo_bono")
@Inheritance(strategy = InheritanceType.JOINED)
public class Inscripcion implements Serializable{
    
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_inscripcion")
    private Long idInscripcion;
    @Column(name = "fecha_inscripcion_sistema")
    private LocalDate fechaInscripcionSistema;
    private String estado;

    @PrePersist
    public void prePersist() {
        fechaInscripcionSistema = LocalDate.now();
    }
}
