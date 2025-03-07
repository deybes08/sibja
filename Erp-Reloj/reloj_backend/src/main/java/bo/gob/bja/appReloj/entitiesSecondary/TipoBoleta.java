package bo.gob.bja.appReloj.entitiesSecondary;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Data;

@Data
@Entity
@Table(name = "tipo_boleta", schema = "public")
public class TipoBoleta implements Serializable{
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_tipo_boleta")
    private Long idTipoBoleta;
    @Column(name = "descripcion")
    private String descripcion;
    @Column(name = "dia")
    private Boolean dia;
    @Column(name = "gose_haber")
    private Boolean goseHaber;
    @Column(name = "estado")
    private Boolean estado;
    @Column(name = "reposicion")
    private Boolean reposicion;
}
