package bo.gob.bja.pbjaGerencial.entitiesSecondary;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;

import lombok.Data;

@Data
@Entity
public class ActivacionPagosDTOMes implements Serializable{
	
    private static final long serialVersionUID = 1L;
    @Id
    
    private String mes;   
    private Integer nrmes;
    @Column(name="CIS_M")
    private Integer cis_M;   
    @Column(name="CPN_M")
    private Integer cpn_M;  
    @Column(name="CPP_M")
    private Integer cpp_M;
    @Column(name="Monto")
    private Integer monto;
    @Column(name="CIS_C")
    private Integer cis_C;
    @Column(name="CPN_C")
    private Integer cpn_C;
    @Column(name="CPP_C")
    private Integer cpp_C;
    @Column(name="Cantidad")
    private Integer cantidad;
}
