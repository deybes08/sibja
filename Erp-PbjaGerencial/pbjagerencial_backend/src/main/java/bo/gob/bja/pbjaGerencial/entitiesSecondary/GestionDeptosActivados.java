package bo.gob.bja.pbjaGerencial.entitiesSecondary;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.Id;

import lombok.Data;

@Data
@Entity
public class GestionDeptosActivados implements Serializable  {

    private static final long serialVersionUID = 1L;
	
	@Id
    private Integer id;
    private String departamento;
    private Long activado;
    private Long cobrado;
    private Double porcentaje;
    private Long porCobrar;
    private Double porcentajePorCobrar;
}
