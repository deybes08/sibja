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
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.PrePersist;
import javax.persistence.PreUpdate;
import javax.persistence.Table;
import javax.servlet.http.HttpServletRequest;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetails;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;

@Entity
@Table(name = "memorandum", schema = "rrhh")
@Data
@Inheritance(strategy = InheritanceType.JOINED)
public class Memorandum implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_memorandum")
    private Long idMemorandum;
    @Column(name = "fecha_registro")
    private LocalDate fechaRegistro;
    @Column(name = "nro_memorandum", nullable = false, length = 100)
    private String nroMemorandum;
    @Column(name = "nombre_archivo")
    private String nombreArchivo;
    @Column(name = "fecha_recepcion")
    private LocalDate fechaRecepcion;
    @Column(name = "resumen")
    private String resumen;
    @Column(name = "fecha_fin")
    private LocalDate fechaFin;
    @Column(name = "motivo_finalizacion")
    private String motivoFinalizacion;

    @JsonIgnoreProperties({ "hibernateLazyInitializer", "handler" })
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_tipo_memorandum")
    private TipoMemorandum tipoMemorandum;

    @JsonIgnoreProperties({ "hibernateLazyInitializer", "handler" })
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idpersona")
    private Empleado empleado;

    @JsonIgnoreProperties({ "hibernateLazyInitializer", "handler" })
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_condicion_laboral")
    private CondicionLaboral condicionLaboral;

    private Boolean memorandumActivo;

    private Boolean cerrado = false;

    /******************** AUDITORIA ********************************/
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
    @Column(length = 40, name = "host_modificacion")
    private String hostModificacion;

    @PrePersist
    public void prePersist() {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.currentRequestAttributes())
                .getRequest();
        fechaCreacion = LocalDateTime.now();
        estadoRegistro = true;
        hostCreacion = request.getRemoteHost();
        usuarioCreacion = request.getUserPrincipal().getName();
        fechaRegistro = LocalDate.now();
    }

    @PreUpdate
    public void preUpdate() {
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
