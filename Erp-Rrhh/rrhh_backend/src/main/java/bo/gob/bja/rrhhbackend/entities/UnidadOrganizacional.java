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

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetails;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import lombok.Data;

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
        fechaModificacion = LocalDateTime.now();
        hostModificacion = obtenerHostRemoto();
        usuarioModificacion = obtenerUsuarioActual(); 
    }

    private String obtenerHostRemoto() {

        // Obtener el contexto de la solicitud actual
        ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        if (attributes == null) {
            return "IP del servidor no disponible";
        }

        // Obtener los detalles de autenticación desde SecurityContextHolder
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !(authentication.getDetails() instanceof WebAuthenticationDetails)) {
            return "IP del servidor no disponible";
        }

        // Obtener los detalles específicos de la autenticación web
        WebAuthenticationDetails details = (WebAuthenticationDetails) authentication.getDetails();

        // Obtener la dirección IP del cliente desde los detalles de autenticación
        return details.getRemoteAddress();
    }

    private String obtenerUsuarioActual() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null) {
            return authentication.getName(); // Nombre de usuario actual
        }
        return "usuario_anonimo"; // Opción por defecto si no se encuentra el usuario actual
    }
            
}
