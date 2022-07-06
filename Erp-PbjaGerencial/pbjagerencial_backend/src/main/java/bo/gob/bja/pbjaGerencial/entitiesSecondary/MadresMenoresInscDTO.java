package bo.gob.bja.pbjaGerencial.entitiesSecondary;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.Id;

import lombok.Data;

@Data
@Entity
public class MadresMenoresInscDTO  implements Serializable{
	
    private static final long serialVersionUID = 1L;

    @Id
	private Integer gestion;
	private Integer madresinscritas;
	private Integer menoresinscritos;
}
