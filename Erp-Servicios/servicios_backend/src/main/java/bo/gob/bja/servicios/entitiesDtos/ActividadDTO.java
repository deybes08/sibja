package bo.gob.bja.servicios.entitiesDtos;

import java.io.Serializable;
import java.time.LocalDate;
import lombok.Data;

@Data
public class ActividadDTO implements Serializable {

    private Long id_brigada;
    private String medico;
    private String departamento;
    private String codigo_departamento;
    private String provincia;
    private String codigo_provincia;
    private String municipio;
    private String codigo_municipio;
    private LocalDate fecha_brigada;
    private Integer total_beneficiarias;
    private String tipo_brigada;
}
