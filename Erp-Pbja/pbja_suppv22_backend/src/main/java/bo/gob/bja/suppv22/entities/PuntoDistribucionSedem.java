package bo.gob.bja.suppv22.entities;

import java.io.Serializable;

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
@Table(name = "punto_distribucion_sedem", schema = "subsidio")
public class PuntoDistribucionSedem implements Serializable{
    
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_punto_distribucion_sedem")
    private Long idPuntoDistribucionSedem;
    private String direccion;
    private String codigo;
    @Column(name = "codigo_punto_distribucion")
    private String codigoPuntoDistribucion;
    private String nombre;
    @Column(length = 20, nullable = true)
    private String longitud;
    @Column(length = 20, nullable = true)
    private String latitud;
    private Boolean estado;

    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_municipio")
    private Municipio municipio;

    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idTipoPuntoDistribucion")
    private TipoPuntoDistribucion tipoPuntoDistribucion;
}
