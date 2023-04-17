package bo.gob.bja.suppv.entitiesDtos;

import bo.gob.bja.suppv.entities.BeneficiarioCondicion;
import bo.gob.bja.suppv.entities.Inscripcion;
import bo.gob.bja.suppv.entities.TipoEmbarazo;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.time.LocalDate;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import lombok.Data;

@Data
@Entity
public class EmbarazoDTO extends Inscripcion{
    
    @Column(name = "numero_embarazo")
    private Integer numeroEmbarazo;
    @Column(name = "fecha_ultima_menstruacion")
    private LocalDate fechaUltimaMenstruacion;
    @Column(name = "fecha_ultimo_parto")
    private LocalDate fechaUltimoParto;
    private Boolean aro;
    private Integer talla;

    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_beneficiario_condicion")
    private BeneficiarioCondicion beneficiarioCondicion;

    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idParametrica")
    private TipoEmbarazo tipoEmbarazo;
    
    private Long idPersona;
    private Long idCorresponsabilidad;
    private LocalDate fechaControl;
    
}
