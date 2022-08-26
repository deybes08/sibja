package bo.gob.bja.pbja.dto;

import java.io.Serializable;
import java.util.List;

import bo.gob.bja.pbja.entities.Paquete;
import lombok.Data;

@Data
public class BeneficiarioHabilitado implements Serializable {
    
    private String nro_celuda;
    private String expedido;
    private String nombres;
    private String apellido_paterno;
    private String apellido_materno;

    private List<Paquete> paquetes;
}
