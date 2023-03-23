package bo.gob.bja.suppv22.entities;

import javax.persistence.Entity;
import javax.persistence.Table;

import lombok.Data;

@Data
@Entity
@Table(name ="tipo_embarazo", schema = "nucleo_bono")
public class TipoEmbarazo extends Parametricas{
    
}
