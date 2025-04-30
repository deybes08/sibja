package bo.gob.bja.suppv.entities;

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
@Table(name = "persona", schema = "historico")
public class PersonaSuppvHistorico implements Serializable{
    
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "DocumentoIdentidad")
    private String documentoIdentidad; 

    @Column(name = "PrimerNombre")
    private String primerNombre;  

    @Column(name = "SegundoNombre")
    private String segundoNombre; 

    @Column(name = "TercerNombre")
    private String tercerNombre; 

    @Column(name = "PrimerApellido")
    private String primerApellido; 

    @Column(name = "SegundoApellido")
    private String segundoApellido; 

    @Column(name = "TercerApellido")
    private String tercerApellido; 

    @Column(name = "FechaNacimiento")
    private LocalDate fechaNacimiento;

    @Column(name = "Condicion")
    private String condicion;

    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_municipio")
    private Municipio municipio;

    /**
     * ******************AUDITORIA*******************************
     */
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

        if (documentoIdentidad != null) {
            documentoIdentidad = documentoIdentidad.toUpperCase();
        }

        if (primerNombre != null) {
            primerNombre = primerNombre.toUpperCase();
        }

        if (segundoNombre != null) {
            segundoNombre = segundoNombre.toUpperCase();
        }

        if (tercerNombre != null) {
            tercerNombre = tercerNombre.toUpperCase();
        }

        if (primerApellido != null) {
            primerApellido = primerApellido.toUpperCase();
        }

        if (segundoApellido != null) {
            segundoApellido = segundoApellido.toUpperCase();
        }

        if (tercerApellido != null) {
            tercerApellido = tercerApellido.toUpperCase();
        }
    }

    @PreUpdate
    public void preUpdate() {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.currentRequestAttributes())
                .getRequest();
        fechaModificacion = LocalDateTime.now();
        hostModificacion = request.getRemoteHost();
        usuarioModificacion = request.getUserPrincipal().getName();

        if (documentoIdentidad != null) {
            documentoIdentidad = documentoIdentidad.toUpperCase();
        }

        if (primerNombre != null) {
            primerNombre = primerNombre.toUpperCase();
        }

        if (segundoNombre != null) {
            segundoNombre = segundoNombre.toUpperCase();
        }

        if (tercerNombre != null) {
            tercerNombre = tercerNombre.toUpperCase();
        }

        if (primerApellido != null) {
            primerApellido = primerApellido.toUpperCase();
        }

        if (segundoApellido != null) {
            segundoApellido = segundoApellido.toUpperCase();
        }

        if (tercerApellido != null) {
            tercerApellido = tercerApellido.toUpperCase();
        }
    }
}
