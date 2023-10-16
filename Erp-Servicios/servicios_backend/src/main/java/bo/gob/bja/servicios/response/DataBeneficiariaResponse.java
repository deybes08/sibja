package bo.gob.bja.servicios.response;

import java.io.Serializable;

import bo.gob.bja.servicios.entitiesDtos.DataBeneficiariaDTO;
import lombok.Data;

@Data
public class DataBeneficiariaResponse extends ServicesResponse implements Serializable{
    
    private DataBeneficiariaDTO dataBeneficiaria; 
}
