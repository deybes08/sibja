package bo.gob.bja.suppv.entities;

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
@Table(name = "edad_gestacional", schema = "nucleo_bono")
public class EdadGestacional extends Parametricas{
    
    @Column(name = "semana_inicial")
    private Integer semanaInicial;
    @Column(name = "semana_final")
    private Integer semanaFinal;
    @Column(name = "dias_inicial")
    private Integer diasInicial;
    @Column(name = "dias_final")
    private Integer diasFinal;
    
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_tipo_edad_gestacional")
    private TipoEdadGestacional tipoEdadGestacional;
}
