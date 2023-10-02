package bo.gob.bja.suppv.entities;

import java.io.Serializable;
import java.time.LocalDate;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.time.LocalDateTime;
import javax.persistence.PrePersist;
import javax.persistence.PreUpdate;
import javax.servlet.http.HttpServletRequest;

import lombok.Data;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

@Data
@Entity
@Table(name = "paquete_habilitado", schema = "subsidio")
public class PaqueteHabilitado implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_paquete_habilitado")
    private Long idPaqueteHabilitado;
    @Column(name = "numero_paquete")
    private Integer numeroPaquete;
    private String estado;
    @Column(name = "fecha_desde")
    private LocalDate fechaDesde;
    @Column(name = "fecha_hasta")
    private LocalDate fechaHasta;
    @Column(name = "mes_gestacion")
    private String mesGestacion;


    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_asignacion_centrosalud")
    private AsignacionCentroSalud asignacionCentroSalud;

    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idControlSubsidio")
    private ControlSubsidio controlSubsidio;
    @Column(name = "fecha_vigente")
    private LocalDate fechaVigente;

    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_parametrica")
    private TipoArea tipoArea;
        
    @Column(columnDefinition = "integer default 0",name = "id_centro_salud_externo")
    private Long idCentroSaludExterno;
    
    @Column(columnDefinition = "boolean default false")
    private Boolean firmado;
    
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
