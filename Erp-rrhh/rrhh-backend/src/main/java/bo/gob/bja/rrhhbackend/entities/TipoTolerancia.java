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
@Table(name ="tipo_tolerancia", schema = "rrhh")
@Data
public class TipoTolerancia implements Serializable{
    
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_tipo_tolerancia")
    private Long idTipoTolerancia;
    @Column(length = 50, nullable = false)
    private String descripcion;
    @Column(nullable = false)
    private Integer duracionMinutos;
    private Boolean estado;
}
