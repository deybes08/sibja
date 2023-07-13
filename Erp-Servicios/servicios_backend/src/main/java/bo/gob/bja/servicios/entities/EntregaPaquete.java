package bo.gob.bja.servicios.entities;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.PrePersist;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.time.LocalDateTime;
import javax.persistence.PreUpdate;
import javax.servlet.http.HttpServletRequest;

import lombok.Data;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

@Data
@Entity
@Table(name = "entrega_paquete", schema = "subsidio")
public class EntregaPaquete implements Serializable{
    
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_entrega_paquete")
    private Long idEntregaPaquete;
    @Column(name = "fecha_entrega")
    private LocalDate fechaEntrega;
    @Column(name = "hora_entrega")
    private LocalTime horaEntrega;

    @Column(name = "nro_distribucion")
    private Long nroDistribucion;
    @Column(name = "entregado_brigada")
    private Boolean entregadoBrigada;

    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idpaquetehabilitado")
    private PaqueteHabilitado paqueteHabilitado;

    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idpuntodistribucionsedem")
    private PuntoDistribucionSedem puntoDistribucionSedem;
    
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
        /*HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.currentRequestAttributes())
                .getRequest();*/
        fechaCreacion = LocalDateTime.now();
        estadoRegistro = true;
        hostCreacion = "";/*request.getRemoteHost();*/
        usuarioCreacion = "";/*request.getUserPrincipal().getName();*/
    }

    @PreUpdate
    public void preUpdate() {
        /*HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.currentRequestAttributes())
                .getRequest();*/
        fechaModificacion = LocalDateTime.now();
        hostModificacion = "";/*request.getRemoteHost();*/
        usuarioModificacion = "";/*request.getUserPrincipal().getName();*/
    }

}
