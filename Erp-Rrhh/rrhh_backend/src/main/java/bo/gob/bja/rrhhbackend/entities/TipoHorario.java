package bo.gob.bja.rrhhbackend.entities;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

import javax.persistence.*;
import javax.servlet.http.HttpServletRequest;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

@Entity
@Table(name ="tipo_horario", schema = "rrhh")
@Data
public class TipoHorario implements Serializable{
    
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_tipo_horario")
    private Long idTipoHorario;
    @Column(length = 100, nullable = false)
    private String descripcion;
    @Column(nullable = false)
    private Boolean lunes;
    @Column(nullable = false)
    private Boolean martes;
    @Column(nullable = false)
    private Boolean miercoles;
    @Column(nullable = false)
    private Boolean jueves;
    @Column(nullable = false)
    private Boolean viernes;
    @Column(nullable = false)
    private Boolean sabado;
    @Column(nullable = false)
    private Boolean domingo;
    @Column(nullable = false)
    private Boolean estadoTipoHorario;
    @Column(nullable = false)
    private Integer duracionMinutos;

    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_tipo_tolerancia")
    private TipoTolerancia tipoTolerancia;

    @JsonIgnoreProperties(value={"tipoHorario", "hibernateLazyInitializer", "handler"}, allowSetters=true)
	@OneToMany(fetch = FetchType.LAZY, mappedBy = "tipoHorario", cascade = CascadeType.ALL)
	private List<TipoHorario> tipoHorario;

    /********************AUDITORIA********************************/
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
