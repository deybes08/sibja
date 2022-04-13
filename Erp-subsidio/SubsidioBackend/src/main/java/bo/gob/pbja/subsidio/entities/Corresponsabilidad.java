package bo.gob.pbja.subsidio.entities;

import java.io.Serializable;
import java.time.LocalDate;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.PrePersist;
import javax.persistence.Table;

import lombok.Data;

@Data
@Entity
@Table(name = "corresponsabilidad", schema = "nucleo_bono")
@Inheritance(strategy = InheritanceType.JOINED)
public class Corresponsabilidad implements Serializable{
    
    private static final long serialVersionUID = 1L;

    @Id
    private Long idCorresponsabilidad;
    private LocalDate fechaRegistro;
    private Boolean discapacidad;

    @PrePersist
    public void prePersist() {
        fechaRegistro = LocalDate.now();
    }
}
