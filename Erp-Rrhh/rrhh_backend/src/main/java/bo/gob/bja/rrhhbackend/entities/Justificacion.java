package bo.gob.bja.rrhhbackend.entities;

import java.io.Serializable;
import java.time.LocalDate;

import javax.persistence.*;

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
    @Column(name = "fecha_inicio", nullable = true)
    private LocalDate fechaInicio;
    @Column(name = "fecha_termino", nullable = true)
    private LocalDate fechaTermino;
    @Column(length = 20,name = "estado_justificacion", nullable = false)
    private String estadoJustificacion;
    @Column(length = 10, name = "nro_formulario", nullable = false)
    private String nroFormulario;
    @Column(name = "bar_code", nullable = true)
    private byte[] barCode;

    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_file_personal")
    private FilePersonal filePersonal;

    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "id_correlativo", nullable = true)
    private Correlativo correlativo;

    @PrePersist
    public void prePersist() {
        fechaSolicitud = LocalDate.now();
    }
}
