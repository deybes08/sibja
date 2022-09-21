package bo.gob.bja.rrhhbackend.entities;

import java.io.Serializable;

import javax.persistence.*;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

@Entity
@Table(name ="limite_permitido", schema = "rrhh")
@Data
@Inheritance(strategy = InheritanceType.JOINED)
public class LimitePermitido implements Serializable{
    
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_limite_permitido")
    private Long idLimitePermitido;

    @Column(length = 250, nullable = false)
    private String descripcion;

    @Column(name = "cantidad_maxima")
    private Integer cantidadMaxima;

    @Column(name = "unidad_tiempo")
    private String unidadTiempo;

    @Column(name = "dias_para_solicitud")
    private Integer diasParaSolicitud;

    private Boolean estado = Boolean.TRUE;

}
