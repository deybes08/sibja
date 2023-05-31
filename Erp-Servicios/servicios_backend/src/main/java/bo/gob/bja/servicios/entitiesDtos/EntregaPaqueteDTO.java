package bo.gob.bja.servicios.entitiesDtos;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;
import javax.persistence.Column;
import lombok.Data;

@Data
public class EntregaPaqueteDTO implements Serializable {

    @Column(name = "id_entrega_paquete")
    private Long idEntregaPaquete;

    @Column(name = "fecha_entrega")
    private LocalDate fechaEntrega;

    @Column(name = "hora_entrega")
    private LocalTime horaEntrega;

    @Column(name = "nro_distribucion")
    private Long nroDistribucion;

    @Column(name = "entregado_brigada")
    private Boolean entregadoBrigada;
    private Long idPaqueteHabilitado;
    
    private Long idPuntoDistribucionSedem;
}
