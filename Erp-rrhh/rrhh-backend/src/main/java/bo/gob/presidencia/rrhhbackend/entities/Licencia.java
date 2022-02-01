package bo.gob.presidencia.rrhhbackend.entities;

import java.time.LocalTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

import lombok.Data;
import javax.persistence.CascadeType;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Entity
@Table(name ="licencia", schema = "rrhh")
@Data
public class Licencia extends Justificacion{
    @Column(name = "hora_inicio", nullable = false)
    private LocalTime horaInicio;
    @Column(name = "hora_termino", nullable = false)
    private LocalTime horaTermino;
    @Column(length = 50,name = "concepto", nullable = false)
    private String concepto;
    @Column(length = 255,name = "adjunto")
    private String adjunto;
    @Column(length = 100,name = "mimetype_adjunto")
    private String mimeTypeAdjunto;
}
