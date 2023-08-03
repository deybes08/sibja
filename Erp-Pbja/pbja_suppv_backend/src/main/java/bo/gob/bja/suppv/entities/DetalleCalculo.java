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
@Table(name = "detalle_calculo", schema = "subsidio")
public class DetalleCalculo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_detalle")
    private Long idDetalle;
    @Column(name = "id_calculo")
    private Long idcalculo;
    private LocalDate desde;
    private LocalDate hasta;
    @Column(name = "primer_paquete", columnDefinition = "boolean default false")
    private Boolean primerPaquete;
    private Integer cantidad;
}
