package bo.gob.bja.rrhhbackend.entities;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.OneToOne;
import javax.persistence.PrimaryKeyJoinColumn;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;
@Data
@Entity
@Table(name ="empleado", schema = "rrhh")
@PrimaryKeyJoinColumn(name = "idpersona")
@DiscriminatorValue("EMPLEADO")
public class Empleado extends Persona{

    @Column(unique = true, nullable = false, length = 20)
    private Integer codigo;

    @JsonIgnoreProperties(value={"empleado", "hibernateLazyInitializer", "handler"}, allowSetters=true)
	@OneToOne(fetch = FetchType.LAZY, mappedBy = "empleado", cascade = CascadeType.ALL)
    private FilePersonal filePersonal;
    
    @Column(name = "condicion_laboral")
    private Boolean condicionLaboral;
}
