package bo.gob.bja.rrhhbackend.entities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;

@Entity
@Table(name="referencia_personal", schema = "rrhh")
@Data
public class ReferenciaPersonal implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_referencia_personal")
    private Long idReferenciaPersonal;

    @Column(length = 100, name = "nombre_supervisor", nullable = false)
    private String nombreSupervisor;

    @Column(length = 100, name="cargo_supervisor", nullable = false)
    private String cargoSupervisor;

    @Column(name = "correo_electronico", nullable = false, length = 100)
    private String correoElectronico;

    @Column(length = 8)
    private Integer telefono;

    /*@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY)*/
    @Column(name = "id_experiencia_laboral")
    private Long idExperienciaLaboral;

}
