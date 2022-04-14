package bo.gob.pbja.subsidio.entities;

import javax.persistence.Column;
import javax.persistence.DiscriminatorColumn;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.Table;

import lombok.Data;

@Data
@Entity
@Table(name ="beneficiario", schema = "nucleo_bono")
@DiscriminatorValue("BENEFICIARIO")
@DiscriminatorColumn(name="type_class")
public class Beneficiario extends Persona{

    @Column(name = "codigo_beneficioario")
    private String codigoBeneficiario;
    private Boolean defuncion;
    @Column(length = 25)
    private String type_class; 
}
