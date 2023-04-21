package bo.gob.bja.suppv.entitiesDtos;

import java.io.Serializable;
import java.time.LocalDate;
import javax.persistence.Column;
import lombok.Data;

@Data
public class PaqueteHabilitadoDTO implements Serializable {

    @Column(name = "id_paquete_habilitado")
    private Long idPaqueteHabilitado;
    @Column(name = "numero_formulario_suppv")
    private String numeroFormularioSuppv;
    @Column(name = "numero_paquete")
    private Integer numeroPaquete;

    private Long idCentroSalud;

    private Long idControlSubsidio;

    @Column(name = "fecha_vigente")
    private LocalDate fechaVigente;

    private Long idPersona;
    private Long idSubsidio;
    private Long id_tipo_paquete;
}
