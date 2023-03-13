package bo.gob.bja.rrhhbackend.entities;

import java.io.Serializable;
import java.time.LocalDateTime;

import javax.persistence.*;
import javax.servlet.http.HttpServletRequest;

import lombok.Data;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

@Entity
@Table(name ="tipo_memorandum", schema = "rrhh")
@Data
public class TipoMemorandum implements Serializable{
    
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_tipo_memorandum")
    private Long idTipoMemorandum;
    private String descripcion;
    @Column(name = "habilitar_para_medico", columnDefinition = "boolean default false")
    private Boolean habilitarParaMedico = false;
    @Column(name = "habilitar_para_administrativo", columnDefinition = "boolean default false")
    private Boolean habilitarParaAdministrativo = false;
    @Column(name = "grupo_asignacion", columnDefinition = "boolean default false")
    private Boolean grupoAsignacion = false;
    @Column(name = "estado")
    private Boolean estado;
    @Column(name = "ver_fecha_fin")
    private Boolean verFechaFin;
    @Column(name = "asignacion_municipio", length = 10)
    private String asignacionMunicipio;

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
        estado = true;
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
