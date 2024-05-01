package bo.gob.bja.bancarizacion.entitiesDtos;

import java.time.LocalDate;

import lombok.Data;

@Data
public class DataDesbancarizadosDTO {
    
    private String nombreCompleto;
    private String documentoIdentidad;
    private LocalDate fechaNacimiento;
    private String observacion;
    private LocalDate fechaRegistro;
    private String usuario; 
    private String motivo;
    private String departamento;
    private LocalDate fechaSolicitud;
}
