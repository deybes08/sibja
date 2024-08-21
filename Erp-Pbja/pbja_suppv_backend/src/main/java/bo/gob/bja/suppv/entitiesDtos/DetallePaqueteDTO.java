package bo.gob.bja.suppv.entitiesDtos;

import java.time.LocalDate;

import lombok.Data;

@Data
public class DetallePaqueteDTO {
    
    private String estado;
    private Long idPaqueteHabilitado;
    private String area;
    private Integer numeroPaquete;
    private LocalDate fechaVigente;
    private String puntoDistribucion;
    private String fechaEntrega;
    private String horaEntrega;
    private Boolean entregaBrigada;
}
