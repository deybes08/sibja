package bo.gob.bja.suppv.entitiesDtos;

import java.io.Serializable;
import java.time.LocalDate;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import lombok.Data;

@Data
@Entity
public class PaqueteHabilitadoDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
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
