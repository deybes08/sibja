package bo.gob.bja.migrador.entitiesSecondary;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.Id;

import lombok.Data;

@Data
@Entity
public class Suppv implements Serializable{
	
    private static final long serialVersionUID = 1L;

    @Id
    private Integer idsuppv ;
    
}
