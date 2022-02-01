package bo.gob.presidencia.appReloj.entities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.io.Serializable;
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

import lombok.Data;

@Entity
@Table(name = "marcador_biometrico", schema = "reloj")
@Data
public class MarcadorBiometrico implements Serializable{
    
    private static final long seerialVersionUID = 1L;
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idmarcador;
    @Column(length = 100)
    private String marca;
    @Column(length = 100)
    private String modelo;
    @Column(length = 50)
    private String ip;
    private Boolean reconocimientofacial;
    private Boolean reconocimientodactilar;
    private Boolean pin;
    private Boolean nfc;
    @Column(length = 250)
    private String ubicacion;
    private Integer puerto;
    @Column(length = 100, name = "nombre_marcador")
    private String nombreMarcador;
    /********************************************************************************/
    @Column(columnDefinition = "boolean default true", name = "estado_registro")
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
    
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idPiso")
    private Piso piso;
       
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
