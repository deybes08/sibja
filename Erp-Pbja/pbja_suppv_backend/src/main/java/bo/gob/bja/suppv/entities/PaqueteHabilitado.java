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
@Table(name = "paquete_habilitado", schema = "subsidio")
public class PaqueteHabilitado implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_paquete_habilitado")
    private Long idPaqueteHabilitado;
    @Column(name = "numero_formulario_suppv")
    private String numeroFormularioSuppv;
    @Column(name = "numero_paquete")
    private Integer numeroPaquete;

    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_asignacion_centrosalud")
    private AsignacionCentroSalud asignacionCentroSalud;

    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idControlSubsidio")
    private ControlSubsidio controlSubsidio;
    @Column(name = "fecha_vigente")
    private LocalDate fechaVigente;

    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_tipo_paquete")
    private TipoPaquete tipoPaquete;
    
    private String estado;
}
