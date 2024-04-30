package bo.gob.bja.bancarizacion.entities;

import javax.persistence.Entity;
import javax.persistence.Table;

import lombok.Data;

@Data
@Entity
@Table(name = "motivo_desbancarizacion", schema = "bancarizacion")
public class MotivoDesbancarizacion extends Parametricas{
    
}
