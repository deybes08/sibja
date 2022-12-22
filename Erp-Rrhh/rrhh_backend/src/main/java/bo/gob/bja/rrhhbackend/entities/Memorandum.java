package bo.gob.bja.rrhhbackend.entities;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

import javax.persistence.*;
import javax.servlet.http.HttpServletRequest;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

@Entity
@Table(name ="memorandum", schema = "rrhh")
@Data
@Inheritance(strategy = InheritanceType.JOINED)
public class Memorandum implements Serializable{
    
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_memorandum")
    private Long idMemorandum;
    @Column(name = "fecha_registro")
    private LocalDate fechaRegistro;
    @Column(name = "nro_memorandum", nullable = false, length = 100)
    private String nroMemorandum;
    @Column(name = "nombre_archivo")
    private String nombreArchivo;
    @Column(name = "fecha_recepcion")
    private LocalDate fechaRecepcion;
    private String resumen;

    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_tipo_memorandum")
    private TipoMemorandum tipoMemorandum;

    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idpersona")
    private Empleado empleado;

    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_condicion_laboral")
    private CondicionLaboral condicionLaboral;
    
    private Boolean memorandumActivo;
    
    private Boolean cerrado = false;

    @PrePersist
    public void prePersist() {
        fechaRegistro = LocalDate.now();
    }

}
