package bo.gob.bja.pbja.entities;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.PrePersist;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;

@Data
@Entity
@Table(name = "entrega_paquete", schema = "subsidio")
public class EntregaPaquete implements Serializable{
    
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_entrega_paquete")
    private Long idEntregaPaquete;
    @Column(name = "fecha_entrega")
    private LocalDate fechaEntrega;
    @Column(name = "hora_entrega")
    private LocalTime horaEntrega;

    @Column(name = "nro_distribucion")
    private Long nroDistribucion;
    @Column(name = "es_brigada")
    private boolean esbrigada;

    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idPaqueteHabilitado")
    private PaqueteHabilitado paqueteHabilitado;

    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idPuntoDistribucionSedem")
    private PuntoDistribucionSedem puntoDistribucionSedem;

    // @PrePersist
    // public void prePersist() {
    //     fechaEntrega = LocalDate.now();
    //     horaEntrega = LocalTime.now();
    // }
}
