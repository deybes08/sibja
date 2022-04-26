package bo.gob.bja.pbja.entities;

import java.time.LocalDate;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

import lombok.Data;

@Data
@Entity
@Table(name ="corresponsabilidad_madre", schema = "nucleo_bono")
public class CorresponsabilidadMadre extends Corresponsabilidad{
    
    private static final long serialVersionUID = 1L;
	
	@Column(name = "numero_embarazon")
    private Integer numeroEmbarazo;
    @Column(name = "fecha_ultima_menstruacion")
    private LocalDate fechaUltimaMenstruacion;
    @Column(name = "fecha_ultimo_parto")
    private LocalDate fechaUltimoParto;
    @Column(name = "diagnostico_cie_10", length = 100)
    private String diagnosticoCie10;
    private Boolean aro;
}
