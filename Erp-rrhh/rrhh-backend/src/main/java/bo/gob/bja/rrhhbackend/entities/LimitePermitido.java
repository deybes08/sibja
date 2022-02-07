package bo.gob.presidencia.rrhhbackend.entities;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Data;

@Entity
@Table(name ="limite_permitido", schema = "rrhh")
@Data
public class LimitePermitido implements Serializable{
    
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_limite_permitido")
    private Long idLimitePermitido;
    @Column(length = 50, nullable = false)
    private String descripcion;
    @Column(name = "cantidad_maxima")
    private Integer cantidadMaxima;
    @Column(length = 50, nullable = false)
    private String periodo;
    @Column(name = "dias_para_solicitud")
    private Integer diasParaSolicitud;
    private Boolean estado;
}
