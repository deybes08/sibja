package bo.gob.bja.suppv22.entities;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;

@Data
@Entity
@Table(name ="corresponsabilidad_gestante", schema = "nucleo_bono")
public class CorresponsabilidadGestante extends Corresponsabilidad{
    
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idInscripcion")
    private Embarazo embarazo;
}
