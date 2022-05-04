package bo.gob.bja.rrhhbackend.entities;

import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.Table;

import lombok.Data;

@Entity
@Table(name ="administrativo", schema = "rrhh")
@DiscriminatorValue("ADMINISTRATIVO")
@Data
public class Administrativo extends Empleado{
    
}
