package bo.gob.bja.rrhhbackend.entities;

import javax.persistence.Entity;
import javax.persistence.Table;

import lombok.Data;

@Data
@Entity
@Table(name ="tipo_adenda", schema = "rrhh")
public class TipoAdenda extends Parametricas{
    
}
