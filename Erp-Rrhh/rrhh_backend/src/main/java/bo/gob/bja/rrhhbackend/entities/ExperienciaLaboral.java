package bo.gob.bja.rrhhbackend.entities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;
import java.time.LocalDate;

@Entity
@Table(name = "experiencia_laboral", schema = "rrhh")
@Data
public class ExperienciaLaboral implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_experiencia_laboral")
    private Long idExperienciaLaboral;

    @Column(length = 150, name = "nombre_cargo", nullable = false)
    private String nombreCargo;

    @Column(name = "fecha_inicio", nullable = false)
    private LocalDate fechaInicio;

    @Column(name = "fecha_conclusion", nullable = false)
    private LocalDate fechaConclusion;

    @Column(name = "duracion_contrato", nullable = false)
    private Integer duracionContrato;

    @Column(length = 50, name = "folio", nullable = true)
    private String folio;

    @Column(length = 255, name = "descripcion", nullable = true)
    private String descripcion;

    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_institucion")
    private Institucion institucion;

    @JsonIgnoreProperties({ "hibernateLazyInitializer", "handler" })
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_file_personal")
    private FilePersonal filePersonal;

}
