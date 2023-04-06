package bo.gob.bja.suppv.entities;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

import lombok.Data;

@Data
@Entity
@Table(name = "edad_gestacional", schema = "nucleo_bono")
public class EdadGestacional extends Parametricas{
    
    @Column(name = "semana_inicial")
    private Integer semanaInicial;
    @Column(name = "semana_final")
    private Integer semanaFinal;
    @Column(name = "mes_gestacion")
    private String mesGestacion;
}
