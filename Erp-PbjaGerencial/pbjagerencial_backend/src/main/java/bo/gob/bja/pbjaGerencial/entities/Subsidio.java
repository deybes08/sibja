package bo.gob.bja.pbjaGerencial.entities;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.PrePersist;
import javax.persistence.PreUpdate;
import javax.persistence.Table;
import javax.servlet.http.HttpServletRequest;

import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import lombok.Data;

@Entity
@Table(name = "subsidio", schema = "subsidio")
@Data
public class Subsidio implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_subsidio")
    private Long idSubsidio;

    @Column(name = "fecha_habilitacion")
    private LocalDate fechaHabilitacion;

    @Column(name = "fecha_conclusion")
    private LocalDate fechaConclusion;

    @Column(name = "subsidio_completo")
    private Boolean subsidioCompleto;

    @Column(name = "id_corresponsabilidad_migrado")
    private Long idCorresponsabilidadMigrado;

    @Column(name = "id_madre_suppv_migrado")
    private Long idMadreSuppvMigrado;

    @Column(name = "numero_formulario_suppv")
    private String numeroFormularioSuppv;

    private String motivo;

    @Column(name = "estado_subsidio")
    private String estadoSubsidio;
    
    @Column(name = "id_tipo_edad_gestacional")
    private Long idTipoEdadGestacional;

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
        subsidioCompleto = false;
        estadoSubsidio = "EN PROCESO";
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
