package bo.gob.bja.rrhhbackend.entities;

import javax.persistence.Entity;
import javax.persistence.Table;

import lombok.Data;

@Data
@Entity
@Table(name = "modalidad", schema = "rrhh")
public class Modalidad extends Parametricas{
    
}
