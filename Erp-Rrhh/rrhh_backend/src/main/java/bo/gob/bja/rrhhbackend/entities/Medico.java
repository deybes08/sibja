package bo.gob.bja.rrhhbackend.entities;

import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.PrimaryKeyJoinColumn;
import javax.persistence.Table;

import lombok.Data;
@Data
@Entity
@Table(name ="medico", schema = "rrhh")
@PrimaryKeyJoinColumn(name = "idpersona")
@DiscriminatorValue("MEDICO")
public class Medico extends Empleado {
    
    private String matriculaColegioMedico;
}
