package bo.gob.bja.pbja.entitiesSecondary;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.Id;

import lombok.Data;

@Data
@Entity
public class Provincia implements Serializable{
    private static final long serialVersionUID = 1L;

    @Id
    private Long Id;
    private String Codigo;
    private String Descripcion;
    private Long IdDepartamento;
}
