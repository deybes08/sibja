package bo.gob.bja.rrhhbackend.entities;

import java.time.LocalDateTime;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.PrePersist;
import javax.persistence.PreUpdate;
import javax.persistence.PrimaryKeyJoinColumn;
import javax.persistence.Table;
import javax.servlet.http.HttpServletRequest;
import lombok.Data;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

@Entity
@Data
@Table(name = "permiso_especial", schema = "rrhh")
@PrimaryKeyJoinColumn(name = "id_justificacion")
public class PermisoEspecial extends Justificacion {

    @Column(name = "aprobado_rrhh")
    private Boolean aprobadoRrhh;
    @Column(name = "aprobado_superior")
    private Boolean aprobadoSuperior;
    
    private Boolean completado;
    
    @Column(name = "cantidad_horas")
    private Integer cantidadHoras;
    
    //auditoria
    @Column(columnDefinition = "boolean default true", nullable = false, name = "estado_registro")
    private Boolean estadoRegistro;
    @Column(length = 25, nullable = false, name = "usuario_creacion")
    private String usuarioCreacion;
    @Column(nullable = false, name = "fecha_creacion")
    private LocalDateTime fechaCreacion;
    @Column(length = 40, nullable = false, name = "host_creacion")
    private String hostCreacion;

    @Column(length = 25, name = "usuario_modificacion")
    private String usuarioModificacion;
    @Column(name = "fecha_modificacion")
    private LocalDateTime fechaModificacion;
    @Column(length = 40, name = "host_modificacion")
    private String hostModificacion;

    private String cite;
    private String hr;
    private String observacion;
    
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
    public void preUpdate() {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.currentRequestAttributes())
                .getRequest();
        fechaModificacion = LocalDateTime.now();
        hostModificacion = request.getRemoteHost();
        usuarioModificacion = request.getUserPrincipal().getName();
    }

}
