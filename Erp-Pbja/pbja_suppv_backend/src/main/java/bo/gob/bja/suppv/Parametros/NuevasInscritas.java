package bo.gob.bja.suppv.Parametros;

import java.io.Serializable;
import java.time.LocalDate;

import lombok.Data;

@Data
public class NuevasInscritas implements Serializable{
    
    private Long idPersona;
    private Long idDepartamento;
    private Long idMunicipio;
    private Long idCentroSalud;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private String tipo;
}
