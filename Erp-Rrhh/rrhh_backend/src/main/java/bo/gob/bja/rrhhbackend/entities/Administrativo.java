package bo.gob.bja.rrhhbackend.entities;

import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.PrimaryKeyJoinColumn;
import javax.persistence.Table;

import lombok.Data;
@Data
@Entity
@Table(name ="administrativo", schema = "rrhh")
@PrimaryKeyJoinColumn(name = "idpersona")
@DiscriminatorValue("ADMINISTRATIVO")
public class Administrativo extends Empleado{
    
}
