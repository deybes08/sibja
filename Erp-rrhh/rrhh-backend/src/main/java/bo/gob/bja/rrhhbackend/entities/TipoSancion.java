package bo.gob.presidencia.rrhhbackend.entities;

import java.io.Serializable;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;

@Entity
@Table(name ="tipo_sancion", schema = "rrhh")
@Data
public class TipoSancion implements Serializable{
 
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_tipo_sancion")
    private Long idTipoSancion;
    @Column(length = 50, nullable = false)
    private String descripcion;
    @Column(name = "dias_haber", length = 50, nullable = false)
    private Double diasHaber;
    private Boolean estado;

    @JsonIgnoreProperties(value={"tipoSancion", "hibernateLazyInitializer", "handler"}, allowSetters=true)
	@OneToOne(fetch = FetchType.LAZY, mappedBy = "tipoSancion", cascade = CascadeType.ALL)
    private TipoInfraccion tipoInfraccion;

}
