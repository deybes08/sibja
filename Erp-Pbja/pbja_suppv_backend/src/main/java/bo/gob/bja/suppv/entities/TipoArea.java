package bo.gob.bja.suppv.entities;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

import lombok.Data;

@Data
@Entity
@Table(name = "tipo_area", schema = "nucleo_bono")
public class TipoArea extends Parametricas{
    
    @Column(name = "dias_limite_recojo")
    private Integer diasLimiteRecojo;
}
