package bo.gob.bja.servicios.entitiesDtos;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;
import javax.persistence.Column;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class EntregaPaqueteDTO implements Serializable {
        
    @Column(name = "id_entrega_paquete")
    private Long idEntregaPaquete;

    //@Schema(name = "Fecha de entrega, String con formato yyyy-MM-dd", example = "2023-09-10", required = true)
    @Column(name = "fecha_entrega")
    private LocalDate fechaEntrega;

    //@Schema(name = "Hora de entrega, String con formato hh:mm:ss", example = "10:02:05", required = true)
    @Schema(type = "String", pattern = "HH:mm:SS")
    LocalTime horaEntrega;

    //@Schema(name = "Número de distribución (ID manejado por SEDEM) Integer", example = "1", required = true)
    @Column(name = "nro_distribucion")
    private Long nroDistribucion;

    //@Schema(name = "Entregado Brigada, Booleano, si el paquete fue entregado en brigada o no", example = "false", required = true)
    @Column(name = "entregado_brigada")
    private Boolean entregadoBrigada;
    
    //@Schema(name = "id Paquete Habilitado, Integer ID único que devuelve el servicio \"Paquetes Habilitados\"", example = "298", required = true)
    private Long idPaqueteHabilitado;
    
    //@Schema(name = "id Punto Distribucion Sedem, Integer ID único del punto sedem donde se entregó el paquete", example = "1", required = true)
    private Long idPuntoDistribucionSedem;
}

