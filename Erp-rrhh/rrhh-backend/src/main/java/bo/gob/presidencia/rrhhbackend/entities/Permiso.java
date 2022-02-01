package bo.gob.presidencia.rrhhbackend.entities;

import java.time.LocalTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

import lombok.Data;
import javax.persistence.CascadeType;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Entity
@Table(name ="permiso", schema = "rrhh")
@Data
public class Permiso extends Justificacion{
    @Column(nullable = false)
    private LocalTime horaInicio;
    @Column(nullable = false)
    private LocalTime horaTermino;
    @Column(length = 50, nullable = false)
    private String concepto;
    @Column(length = 100, nullable = true)
    private String motivo;
}
