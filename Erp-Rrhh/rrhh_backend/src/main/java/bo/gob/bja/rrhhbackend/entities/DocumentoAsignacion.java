package bo.gob.bja.rrhhbackend.entities;

import java.io.Serializable;
import java.time.LocalDate;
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
import javax.persistence.Table;
import javax.servlet.http.HttpServletRequest;

import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;

@Data
@Entity
@Table(name = "documento_asignacion", schema = "rrhh")
public class DocumentoAsignacion implements Serializable{
    
    private static final long serialVersionUID = 1L;
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_documento_asignacion")
    private Long idDocumentoAsignacion;
    @Column(name = "nro_documento_asignacion")
    private String nroDocumentoAsignacion;
    @Column(name = "fecha_asignacion")
    private LocalDate fechaAsignacion;
    private Boolean activo;

    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idpersona")
    private Medico medico;

    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_memorandum")
    private Memorandum memorandum;
    
    private Boolean cerrado;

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
