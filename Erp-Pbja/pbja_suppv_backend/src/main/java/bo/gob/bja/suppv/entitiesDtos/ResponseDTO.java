package bo.gob.bja.suppv.entitiesDtos;

import bo.gob.bja.suppv.entities.CronogramaGestacional;
import java.io.Serializable;
import java.util.List;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import lombok.Data;

@Data
public class ResponseDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Integer codigo;
    private Integer status;
    private String mensaje;
    private List<CronogramaGestacional> cronogramaGestacional;
}
