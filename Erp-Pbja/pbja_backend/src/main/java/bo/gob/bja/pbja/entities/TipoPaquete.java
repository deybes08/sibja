package bo.gob.bja.pbja.entities;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Data;

@Data
@Entity
@Table(name = "tipo_paquete", schema = "subsidio")
public class TipoPaquete implements Serializable{
    
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_tipo_paquete")
    private Long idTipoPaquete;
    @Column(name = "descripcion_tipo_paquete", length = 150)
    private String descripcionTipoPaquete;
    private Boolean estado;
    @Column(name = "dias_limite_recojo")
    private Integer diasLimiteRecojo;
}
