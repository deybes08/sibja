package bo.gob.bja.pbjaGerencial.entitiesSecondary;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.Id;

import lombok.Data;

@Data
@Entity
public class Municipio implements Serializable{
    
    private static final long serialVersionUID = 1L;

    @Id
    private Long Id;
    private String Codigo;
    private String Descripcion;
    private Long IdProvincia;
}
