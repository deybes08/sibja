package bo.gob.bja.bancarizacion.entitiesDtos;

import java.time.LocalDate;

import bo.gob.bja.bancarizacion.entities.Departamento;
import bo.gob.bja.bancarizacion.entities.MotivoDesbancarizacion;
import lombok.Data;

@Data
public class DataDesbancarizacionDTO {
    
    private String hojaDeRuta;
    private String nroDocumento;
    private String tipo;
    private Departamento Departamento;
    private MotivoDesbancarizacion motivo;
    private LocalDate fechaSolicitud;
}
