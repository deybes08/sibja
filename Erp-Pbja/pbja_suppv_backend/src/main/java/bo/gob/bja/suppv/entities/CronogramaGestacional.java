package bo.gob.bja.suppv.entities;

import java.io.Serializable;
import java.time.LocalDate;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;

@Data
@Entity
@Table(name = "cronograma_gestacional", schema = "nucleo_bono")
public class CronogramaGestacional implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_cronograma_gestacional")
    private Long idCronogramaGestacional;
    private LocalDate desde;
    private LocalDate hasta;
    @Column(name = "fecha_control")
    private LocalDate fechaControl;
    @Column(name = "nro_paquete")
    private Integer nroPaquete;
    @Column(name = "mes_gestacion")
    private String mesGestacion;

    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_subsidio")
    private Subsidio subsidio;
}
