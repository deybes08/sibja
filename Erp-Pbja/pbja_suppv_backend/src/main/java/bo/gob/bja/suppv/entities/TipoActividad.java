package bo.gob.bja.suppv.entities;

import javax.persistence.Entity;
import javax.persistence.Table;

import lombok.Data;

@Data
@Entity
@Table(name = "tipo_actividad", schema = "nucleo_bono")
public class TipoActividad extends Parametricas{
    
}
