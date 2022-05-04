package bo.gob.bja.rrhhbackend.entities;

import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;

@Entity
@Table(name ="medico", schema = "rrhh")
@DiscriminatorValue("MEDICO")
@Data
public class Medico extends Empleado {
    
    private String matriculaColegioMedico;

    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idCentroSalud")
    private CentroSalud centroSalud;
}
