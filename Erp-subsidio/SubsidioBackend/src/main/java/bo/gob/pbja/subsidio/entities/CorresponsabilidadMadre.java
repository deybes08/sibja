package bo.gob.pbja.subsidio.entities;

import java.time.LocalDate;

import javax.persistence.Entity;
import javax.persistence.Table;

import lombok.Data;

@Data
@Entity
@Table(name ="corresponsabilidad_madre", schema = "nucleo_bono")
public class CorresponsabilidadMadre extends Corresponsabilidad{
    
    private Integer numeroEmbarazo;
    private LocalDate fechaUltimaMenstruacion;
    private LocalDate fechaUltimoParto;
    private float talla;
    private String diagnosticoCie10;
    private Boolean aro;
}
