package bo.gob.presidencia.appeo.entities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.PrePersist;
import javax.persistence.PreUpdate;
import javax.persistence.Table;
import javax.servlet.http.HttpServletRequest;
import lombok.Data;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

@Entity
@Table(name="unidad_organizacional", schema = "estructura_organizacional")
@Data
public class UnidadOrganizacional implements Serializable{
    
    private static final long serialVersionUID = 1L;
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long iduo;    
    @Column(length = 150)
    private String descripcion;
    @Column(length = 10, nullable = false)
    private String sigla;
    @Column(length = 250)
    private String funcion;
    @Column(name = "fecha_inicio")
    private LocalDate fechaInicio;
    @Column(name = "fecha_fin")
    private LocalDate fechaFin;
    @Column(nullable = false)
    private Integer estado;
    
    /********************AUDITORIA************************/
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
         
    @JsonIgnoreProperties(value={"unidadOrganizacional", "hibernateLazyInitializer", "handler"}, allowSetters=true)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idda",nullable = false)
    private DireccionAdministrativa direccionAdministrativa;
    
    /*@JsonIgnoreProperties(value={"unidadorganizacional", "hibernateLazyInitializer", "handler"}, allowSetters=true)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_padre",nullable = true)
    private UnidadOrganizacional padre; 
    
    @JsonIgnoreProperties(value={"unidadorganizacional", "hibernateLazyInitializer", "handler"}, allowSetters=true)
    @OneToMany(fetch = FetchType.LAZY, mappedBy = "padre")
    private List<UnidadOrganizacional> hijos;*/
  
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
