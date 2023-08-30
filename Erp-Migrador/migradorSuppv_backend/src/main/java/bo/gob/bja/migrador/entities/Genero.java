package bo.gob.bja.migrador.entities;

import javax.persistence.Entity;
import javax.persistence.Table;

import lombok.Data;

@Entity
@Table(name ="genero", schema = "rrhh")
@Data
public class Genero extends Parametricas{
    
}
