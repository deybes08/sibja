package bo.gob.bja.rrhhbackend.entities;

import java.io.Serializable;
import java.time.LocalDateTime;

import javax.persistence.*;
import javax.servlet.http.HttpServletRequest;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

@Entity
@Table(name ="infraestructura", schema = "rrhh")
@Data
public class Infraestructura implements Serializable{
    
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_infraestructura")
    private Long idInfraestructura;
    @Column(length = 100, nullable = false)
    private String descripcion;
    @Column(length = 20, nullable = true)
    private String latitud;
    @Column(length = 20, nullable = true)
    private String longitud; 
    private Boolean estado;
    
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_departamento")
    private Departamento departamento;

    /********************AUDITORIA********************************/
    @Column(columnDefinition = "boolean default true", nullable = false, name = "estado_registro")
    private Boolean estadoRegistro;
    @Column(length = 25, name = "usuario_creacion")
    private String usuarioCreacion;
    @Column(name = "fecha_creacion")
    private LocalDateTime fechaCreacion;
    @Column(length = 40, name = "host_creacion")
    private String hostCreacion;

    @Column(length = 25, name = "usuario_modificacion")
    private String usuarioModificacion;
    @Column(name = "fecha_modificacion")
    private LocalDateTime fechaModificacion;
    @Column( length = 40, name = "host_modificacion")
    private String hostModificacion;

    @PrePersist
    public void prePersist() {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.currentRequestAttributes())
                .getRequest();
        fechaCreacion = LocalDateTime.now();
        estadoRegistro = true;
        hostCreacion = request.getRemoteHost();
        usuarioCreacion = request.getUserPrincipal().getName();
        estado = true;
    }

    @PreUpdate
    public void preUpdate(){
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.currentRequestAttributes())
                .getRequest();
        fechaModificacion = LocalDateTime.now();
        hostModificacion = request.getRemoteHost();
        usuarioModificacion = request.getUserPrincipal().getName();
    }
}
