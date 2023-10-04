package bo.gob.bja.suppv.entitiesDtos;

import java.io.Serializable;
import java.time.LocalDate;
import javax.persistence.Column;
import lombok.Data;

@Data
public class PaqueteHabilitadoDTO implements Serializable {

    @Column(name = "id_paquete_habilitado")
    private Long idPaqueteHabilitado;
    
    @Column(name = "numero_paquete")
    private Integer numeroPaquete;

    private Long idCentroSalud;

    private Long idControlSubsidio;

    @Column(name = "fecha_vigente")
    private LocalDate fechaVigente;

    private Long idPersona;
    private Long idSubsidio;
    private Long idParametrica;
    
    
    @Column(name = "fecha_control")
    private LocalDate fechaControl;
    private Long idCentroSaludExterno;
    private Boolean firmado;
    private String pin;
}
