package bo.gob.bja.pbjaGerencial.entitiesSecondary;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.Id;

import lombok.Data;

@Data
@Entity
public class Medico implements Serializable{

    private static final long serialVersionUID = 1L;

    @Id
    private String Id; 
    private String nombres;
    private String primerApellido; 
    private String segundoApellido; 
    private String tercerApellido;
    private String documentoIdentidad;
}
