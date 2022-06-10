package bo.gob.bja.pbja.entities;

import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.Table;

import lombok.Data;

@Data
@Entity
@Table(name ="gestante", schema = "nucleo_bono")
@DiscriminatorValue("GESTANTE")
public class Gestante extends Beneficiario{
    
}
