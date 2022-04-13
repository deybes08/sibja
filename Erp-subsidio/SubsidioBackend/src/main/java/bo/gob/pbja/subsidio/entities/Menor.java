package bo.gob.pbja.subsidio.entities;

import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;

@Data
@Entity
@Table(name ="menor", schema = "nucleo_bono")
@DiscriminatorValue("MENOR")
public class Menor extends Beneficiario{
    
    private String partida;
    private String folio;

    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idLocalidad")
    private Localidad localidad;
}
