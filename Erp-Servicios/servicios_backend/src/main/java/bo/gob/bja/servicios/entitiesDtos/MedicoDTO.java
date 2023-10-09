package bo.gob.bja.servicios.entitiesDtos;

import java.io.Serializable;
import lombok.Data;

@Data
public class MedicoDTO implements Serializable{
    
    private Long id_medico;
    private String nro_documento;
    private String primer_apellido;
    private String segundo_apellido;
    private String tercer_apellido;    
    private String nombres;
}
