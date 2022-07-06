package bo.gob.bja.rrhhbackend.entities;

import javax.persistence.Entity;
import javax.persistence.Table;

import lombok.Data;

@Entity
@Table(name ="tipoDocumentoSegip", schema = "rrhh")
@Data
public class TipoDocumentoSegip extends Parametricas {
    
}
