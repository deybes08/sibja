package bo.gob.bja.pbja.entities;

import java.time.LocalDate;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;

@Data
@Entity
@Table(name = "embarazo", schema = "nucleo_bono")
public class Embarazo extends Inscripcion{
    
    @Column(name = "numero_embarazo")
    private Integer numeroEmbarazo;
    @Column(name = "fecha_ultima_menstruacion")
    private LocalDate fechaUltimaMenstruacion;
    @Column(name = "fecha_ultimo_parto")
    private LocalDate fechaUltimoParto;
    @Column(name = "fecha_inscripcion")
    private LocalDate fechaInscripcoin;
    private Boolean aro;

    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idpersona")
    private Gestante gestante;

    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idParametrica")
    private TipoEmbarazo tipoEmbarazo;
}
