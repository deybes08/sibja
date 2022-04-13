package bo.gob.pbja.subsidio.entities;

import javax.persistence.Entity;
import javax.persistence.Table;

import lombok.Data;

@Data
@Entity
@Table(name ="beneficiario", schema = "bancarizacion")
public class Beneficiario extends Persona{

    private String codigoBeneficiario;
    private Boolean defuncion; 
}
