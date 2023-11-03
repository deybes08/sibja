package bo.gob.bja.servicios.entitiesDtos;

import java.io.Serializable;
import java.time.LocalDate;
import lombok.Data;

@Data
public class ActividadDTO implements Serializable {

    private Long id_actividad;
    private String medico;
    private String departamento;
    private String provincia;
    private String municipio;
    private LocalDate desde;
    private Integer total_paquetes;
}
