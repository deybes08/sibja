package bo.gob.bja.rrhhbackend.dto;

import lombok.Data;

@Data
public class BirtDayEmpleadoDTO {
    
    private String nombreCompleto;
    private String fechaNacimiento;
    private String nroDocumento;
    private String tipoEmpleado;
    private String lugarTrabajo;
    private String foto;
}
