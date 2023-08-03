package bo.gob.bja.suppv.entities;

import java.io.Serializable;
import java.time.LocalDate;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "calculo", schema = "subsidio")
public class Calculo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_calculo")
    private Long idCalculo;
    private LocalDate fum;
    @Column(name = "primer_control")
    private LocalDate primerControl;
    @Column(name = "primer_paquete")
    private Integer primerPaquete;
    @Column(name = "semana_actual")
    private Integer semanaActual;
    @Column(name = "cantidad_paquetes")
    private Integer cantidadPaquetes;
}
