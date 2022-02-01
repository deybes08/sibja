package bo.gob.presidencia.appeo.entities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.PrePersist;
import javax.persistence.PreUpdate;
import javax.persistence.Table;
import javax.servlet.http.HttpServletRequest;
import lombok.Data;

import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

@Entity
@Table(name="entidad", schema = "estructura_organizacional")
@Data
public class Entidad implements Serializable{
    
    private static final long serialVersionUID = 1L;
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long identidad;
    @Column(length = 5)
    private String codigo;
    @Column(length = 150)
    private String descripcion;
    @Column(length = 10, nullable = false)
    private String sigla;
    
    /*********************AUDITORIA**************************************/     
    @Column(columnDefinition = "boolean default true", nullable = false, name = "estado_registro")
    private Boolean estadoRegistro;    
    @Column(length = 25,name = "usuario_creacion", nullable = false )
    private String usuarioCreacion;
    @Column(nullable = false, name = "fecha_creacion")
    private LocalDateTime fechaCreacion;
    @Column(length = 40, name = "host_creacion", nullable = false)
    private String hostCreacion;
    
    @Column(length = 25, name = "usuario_modificacion")
    private String usuarioModificacion;    
    @Column(name = "fecha_modificacion")
    private LocalDateTime fechaModificacion;    
    @Column( length = 40, name = "host_modificacion")
    private String hostModificacion;
    
    @JsonIgnoreProperties(value = {"entidad", "hibernateLazyInitializer", "handler"}, allowSetters = true)
    @OneToMany(fetch = FetchType.LAZY, mappedBy = "entidad", cascade = CascadeType.ALL)
    private List<Organigrama> organigrama;
    
    @PrePersist
    public void prePersist() {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.currentRequestAttributes())
           .getRequest();
           fechaCreacion = LocalDateTime.now();
           estadoRegistro = true;
           hostCreacion = request.getRemoteHost();
           usuarioCreacion =request.getUserPrincipal().getName();
    }

    @PreUpdate
    public void preUpdate(){
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.currentRequestAttributes())
        .getRequest();
        fechaModificacion = LocalDateTime.now();
        hostModificacion = request.getRemoteHost();
        usuarioModificacion =request.getUserPrincipal().getName(); 
    }
}   
