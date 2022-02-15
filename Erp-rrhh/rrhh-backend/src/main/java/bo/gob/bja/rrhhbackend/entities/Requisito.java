package bo.gob.bja.rrhhbackend.entities;

import javax.persistence.Entity;
import javax.persistence.Table;

import lombok.Data;

@Data
@Entity
@Table(name ="requisito", schema = "rrhh")
public class Requisito extends Parametricas{
    
}
