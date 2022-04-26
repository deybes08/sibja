package bo.gob.bja.pbja.entities;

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
@Table(name = "corresponsabilidad", schema = "nucleo_bono")
@Inheritance(strategy = InheritanceType.JOINED)
public class Corresponsabilidad implements Serializable{
    
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_corresponsabilidad")
    private Long idCorresponsabilidad;
    @Column(name = "fecha_registro")
    private LocalDate fechaRegistro;
    private Boolean discapacidad;
    @Column(name = "id_medico", length = 15)
    private String idMedico;

    @PrePersist
    public void prePersist() {
        fechaRegistro = LocalDate.now();
    }
}
