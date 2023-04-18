package bo.gob.bja.suppv.entitiesDtos;

import java.io.Serializable;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import lombok.Data;

@Data
@Entity
public class AsignacionTitularSuppvDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_asignacion_titular_suppv")
    private Long idAsignacionTitularSuppv;
    private Long idSubsidio;
    private Long idPersona;

}
