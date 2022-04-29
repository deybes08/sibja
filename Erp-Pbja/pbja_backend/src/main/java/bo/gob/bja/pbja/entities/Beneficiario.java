package bo.gob.bja.pbja.entities;

import javax.persistence.Column;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.Table;

import lombok.Data;

@Data
@Entity
@Table(name ="beneficiario", schema = "nucleo_bono")
@DiscriminatorValue("BENEFICIARIO")
//@DiscriminatorColumn(name="type_class")
public class Beneficiario extends Persona{

    @Column(name="codigo_beneficiario", length = 15)
    private String codigoBeneficiario;
    private Boolean defuncion;
    @Column(length = 15)
    private String departamento;
    @Column(length = 25)
    private String provincia;
    @Column(length = 25)
    private String mucicpio;
    @Column(length = 15)
    private String pais;
    
  /*  @Column(length = 25)
    private String type_class;*/ 
}
