package bo.gob.presidencia.rrhhbackend.entities;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;

@Entity
@Table(name ="tipo_infraccion", schema = "rrhh")
@Data
public class TipoInfraccion implements Serializable{
    
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_tipo_infraccion")
    private Long idTipoInfraccion;
    @Column(nullable = false, length = 100)
    private String descripcion;
    @Column(name = "desde_min", nullable = false)
    private Integer desdeMin;
    @Column(name = "hasta_min", nullable = false)
    private Integer hastaMin;
    @Column(name = "nro_repeticiones", nullable = false)
    private Integer nroRepeticiones;
    @Column(name = "dias", nullable = false)
    private Integer dias;
    @Column(nullable = false, length = 100)
    private String continuidad;

    @JsonIgnoreProperties(value={"tipoInfraccion", "hibernateLazyInitializer", "handler"}, allowSetters=true)
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idTipoSancion")
    private TipoSancion tipoSancion;

}
