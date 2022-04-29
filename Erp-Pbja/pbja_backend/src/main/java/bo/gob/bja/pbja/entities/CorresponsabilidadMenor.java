package bo.gob.bja.pbja.entities;

import javax.persistence.Entity;
import javax.persistence.Table;

import lombok.Data;

@Data
@Entity
@Table(name ="corresponsabilidad_menor", schema = "nucleo_bono")
public class CorresponsabilidadMenor extends Corresponsabilidad{
	
    private static final long serialVersionUID = 1L;
    
}
