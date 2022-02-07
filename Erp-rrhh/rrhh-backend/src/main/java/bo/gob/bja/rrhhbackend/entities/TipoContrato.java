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
@Table(name ="tipo_contrato", schema = "rrhh")
@Data
public class TipoContrato implements Serializable{

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_tipo_contrato")
    private Long idTipoContrato;
    @Column(name = "tipo_contrato", length = 50, nullable = false)
    private String tipoContrato;
    private Boolean estado;
}
