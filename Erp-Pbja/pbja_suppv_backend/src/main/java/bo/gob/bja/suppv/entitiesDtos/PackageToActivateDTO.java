package bo.gob.bja.suppv.entitiesDtos;

import java.time.LocalDate;

import lombok.Data;

@Data
public class PackageToActivateDTO {
    
    private String nroDocumento;
    private LocalDate fechaNacimiento;
    private String nombreCompleto;
    private LocalDate fechaHabilitacion;
    private String numeroFormulario;
    private Integer numeroPaquete;
}
