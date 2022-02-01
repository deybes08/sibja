package bo.gob.presidencia.rrhhbackend.entities;

import java.io.Serializable;
import java.time.LocalDate;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.PrePersist;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;

@Entity
@Table(name ="justificacion", schema = "rrhh")
@Data
@Inheritance(strategy = InheritanceType.JOINED)
public class Justificacion implements Serializable{
    
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_justificacion")
    private Long idJustificacion;
    @Column(name = "fecha_solicitud", nullable = false)
    private LocalDate fechaSolicitud;
    @Column(name = "fecha_inicio", nullable = false)
    private LocalDate fechaInicio;
    @Column(name = "fecha_termino", nullable = false)
    private LocalDate fechaTermino;
    @Column(length = 20,name = "estado_justificacion", nullable = false)
    private String estadoJustificacion;

    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idFilePersonal")
    private FilePersonal filePersonal;

    @PrePersist
    public void prePersist() {
        fechaSolicitud = LocalDate.now();
    }
}
