package bo.gob.bja.suppv22.entities;

import javax.persistence.Column;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.PrimaryKeyJoinColumn;
import javax.persistence.Table;

import lombok.Data;

@Data
@Entity
@Table(name ="empleado", schema = "rrhh")
@PrimaryKeyJoinColumn(name = "idpersona")
@DiscriminatorValue("EMPLEADO")
public class Empleado extends Persona{

    @Column(unique = true, nullable = false, length = 20)
    private Integer codigo;
}
