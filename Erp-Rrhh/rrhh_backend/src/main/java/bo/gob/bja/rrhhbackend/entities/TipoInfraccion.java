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
@Table(name ="tipo_infraccion", schema = "rrhh")
@Data
public class TipoInfraccion implements Serializable{
    
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_tipo_infraccion")
    private Long idTipoInfraccion;
    @Column(nullable = false, length = 100)
    private String descripcion;
    @Column(name = "desde_min", nullable = false)
    private Integer desdeMin;
    @Column(name = "hasta_min", nullable = false)
    private Integer hastaMin;
    @Column(name = "nro_repeticiones", nullable = false)
    private Integer nroRepeticiones;
    @Column(name = "dias", nullable = false)
    private Integer dias;
    @Column(nullable = false, length = 100)
    private String continuidad;

    @JsonIgnoreProperties(value={"tipoInfraccion", "hibernateLazyInitializer", "handler"}, allowSetters=true)
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_tipo_sancion")
    private TipoSancion tipoSancion;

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
