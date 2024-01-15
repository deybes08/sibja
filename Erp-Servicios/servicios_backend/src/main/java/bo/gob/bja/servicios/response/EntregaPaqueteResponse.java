package bo.gob.bja.servicios.response;

import bo.gob.bja.servicios.entitiesDtos.EntregaPaqueteDTO;
import java.io.Serializable;
import lombok.Data;

@Data
public class EntregaPaqueteResponse extends ServicesResponse implements Serializable {

    public EntregaPaqueteDTO entregaPaquete;
}
