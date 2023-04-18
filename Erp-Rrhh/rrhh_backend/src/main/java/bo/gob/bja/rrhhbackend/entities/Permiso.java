package bo.gob.bja.rrhhbackend.entities;

import java.time.LocalTime;

import javax.persistence.*;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@Entity
@Table(name ="permiso", schema = "rrhh")
@Data
public class Permiso extends Justificacion {

    @Column(nullable = true)
    private LocalTime horaInicio;

    @Column(nullable = true)
    private LocalTime horaTermino;

    @Column(length = 100, nullable = false)
    private String concepto;

    @Column(length = 150, nullable = true)
    private String motivo;

    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_limite_permitido")
    private TipoPermiso tipoPermiso;

}
