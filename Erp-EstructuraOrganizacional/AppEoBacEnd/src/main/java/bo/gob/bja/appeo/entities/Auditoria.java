package bo.gob.presidencia.appeo.entities;

import java.io.Serializable;
import java.time.LocalDate;
import javax.persistence.Column;
import javax.persistence.MappedSuperclass;
import javax.persistence.PrePersist;
import javax.persistence.PreUpdate;
import javax.servlet.http.HttpServletRequest;
import lombok.Data;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

@Data
@MappedSuperclass
public class Auditoria implements Serializable {
    
  
    
    @Column(length = 25, nullable = false, name = "usuario_creacion")
    private String usuarioCreacion;
    @Column(nullable = false, name = "fecha_creacion")
    private LocalDate fechaCreacion;
    @Column(length = 40, nullable = false, name = "host_creacion")
    private String hostCreacion;
    
    @Column(length = 25, name = "usuario_modificacion")
    private String usuarioModificacion;
    @Column(name = "fecha_modificacion")
    private LocalDate fechaModificacion;    
    @Column( length = 40, name = "host_modificacion")
    private String hostModificacion;
    
    @PrePersist
    public void prePersist() {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.currentRequestAttributes())
           .getRequest();
        fechaCreacion= LocalDate.now();
        hostCreacion=request.getRemoteHost();
        usuarioCreacion= request.getUserPrincipal().getName();
    }
    
    @PreUpdate
    public void preUpdate() {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.currentRequestAttributes())
           .getRequest();
        fechaModificacion=LocalDate.now();
        hostModificacion=request.getRemoteAddr();
        usuarioModificacion=request.getUserPrincipal().getName();
    }
     
}
