package bo.gob.bja.suppv22.entities;

import javax.persistence.Entity;
import javax.persistence.Table;

import lombok.Data;

@Data
@Entity
@Table(name = "causa_autorizacion_subsidio", schema = "subsidio")
public class CausaAutorizacionSubsidio extends Parametricas {
    
}
