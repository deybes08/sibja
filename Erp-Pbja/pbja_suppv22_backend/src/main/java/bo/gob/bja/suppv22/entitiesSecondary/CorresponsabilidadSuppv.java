package bo.gob.bja.suppv22.entitiesSecondary;

import java.io.Serializable;
import java.time.LocalDate;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Data;

@Data
@Entity
@Table(name ="CorresponsabilidadMadres", schema = "dbo")
public class CorresponsabilidadSuppv implements Serializable{
    
    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "Id")
    private Long id;
    @Column(name = "NumeroEmbarazo")
    private Integer numeroEmbarazo;
    @Column(name = "FechaInscripcion")
    private LocalDate fechaInscripcion;
    @Column(name = "FechaUltimaMenstruacion")
    private LocalDate fechaUltimaMenstruacion;
    @Column(name = "FechaUltimoParto")
    private String fechaUltimoParto;

    @Column(name = "TallaCm")
    private Double tallaCm;
    @Column(name = "TipoEmbarazo")
    private String tipoEmbarazo;
    @Column(name = "ARO")
    private boolean aro;

    @Column(name = "UltimoControl")
    private String ultimoControl;
    @Column(name = "FechaUltimoControl")
    private LocalDate fechaUltimoControl;
}
