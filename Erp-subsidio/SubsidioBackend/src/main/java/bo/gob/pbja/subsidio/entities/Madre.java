package bo.gob.pbja.subsidio.entities;

import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.Table;

import lombok.Data;

@Data
@Entity
@Table(name ="madre", schema = "nucleo_bono")
@DiscriminatorValue("MADRE")
public class Madre extends Beneficiario{
    
}
