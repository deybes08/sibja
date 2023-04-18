package bo.gob.bja.suppv.entitiesDtos;

import bo.gob.bja.suppv.entities.CentroSalud;
import bo.gob.bja.suppv.entities.DocumentoAsignacion;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.io.Serializable;
import java.time.LocalDateTime;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.PrePersist;
import javax.persistence.PreUpdate;
import javax.servlet.http.HttpServletRequest;
import lombok.Data;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

@Data
@Entity
public class AsignacionCentroSaludDTO implements Serializable{
    
    private static final long serialVersionUID = 1L;
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_asignacion_centrosalud")
    private Long idAsignacionCentrosalud;
    private Boolean activo;

    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_centro_salud")
    private CentroSalud centroSalud;

    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_documento_asignacion")
    private DocumentoAsignacion documentoAsignacion;

    /********************AUDITORIA********************************/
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
        activo = true;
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
