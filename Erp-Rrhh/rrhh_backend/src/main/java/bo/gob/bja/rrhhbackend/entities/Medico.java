package bo.gob.bja.rrhhbackend.entities;

import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.PrimaryKeyJoinColumn;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;
@Data
@Entity
@Table(name ="medico", schema = "rrhh")
@PrimaryKeyJoinColumn(name = "idpersona")
@DiscriminatorValue("MEDICO")
public class Medico extends Empleado {
    
    private String matriculaColegioMedico;

    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idAsignacionRedsaludCentrosalud")
    private AsignacionRedsaludCentrosalud asignacionRedsaludCentrosalud;
}
