package bo.gob.bja.suppv.entitiesSecondary;

import java.io.Serializable;
import java.time.LocalDate;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import lombok.Data;

@Data
@Entity
public class CorresponsabilidadesSuppv implements Serializable{
 
    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "Id")
    private Long id;
    @Column(name = "IdMadre")
    private Long idMadre;
    @Column(name = "NumeroEmbarazo")
    private String numeroEmbarazo;
    @Column(name = "FechaRegistro")
    private LocalDate fechaRegistro;
    @Column(name = "FechaUltimaMenstruacion")
    private LocalDate fechaUltimaMenstruacion;
    @Column(name = "FechaUltimoParto")
    private LocalDate fechaUltimoParto;
    @Column(name = "CodigoBeneficiario")
    private String codigoBeneficiario;   
    @Column(name = "TipoInscripcionMadre")
    private String tipoInscripcionMadre;
    @Column(name = "Embarazo")
    private String embarazo;
    @Column(name = "TallaCm")
    private Integer talla;
    @Column(name = "ARO")
    private Integer aro;
    private String diagnostico;
    
    
    
}
