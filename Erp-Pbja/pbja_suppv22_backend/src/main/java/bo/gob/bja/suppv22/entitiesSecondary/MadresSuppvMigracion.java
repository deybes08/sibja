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
@Table(name ="Madres_SUPPV", schema = "dbo")
public class MadresSuppvMigracion implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "Id")
    private Long id;

    @Column(name = "IdMadre")
    private Long idMadre;
    @Column(name = "IdMadreSUPPV")
    private Long idMadreSuppv;
    @Column(name = "Permitido")
    private String permitido;
    @Column(name = "Causa")
    private String causa;
    @Column(name = "NroEmbarazo")
    private int nroEmbarazo;
    @Column(name = "FUM")
    private LocalDate fum;
    @Column(name = "ARO")
    private boolean aro;
    @Column(name = "TipoPaquete")
    private String tipoPaquete;
    @Column(name = "NroPaquete")
    private int nroPaquete;
    @Column(name = "NroFormulario")
    private String nroFormulario;
    @Column(name = "FechaControlMedico")
    private LocalDate fechaControlMedico;
    @Column(name = "FechaVigencia")
    private LocalDate fechaVigencia;
    @Column(name = "CodigoEstablecimiento")
    private String codigoEstablecimiento;
    @Column(name = "DocumentoIdentidadMedico")
    private String documentoIdentidadMedico;
    @Column(name = "IdCorresponsabilidadMadre")
    private Long idCorresponsabilidadMadre;
    @Column(name = "FUP")
    private LocalDate fup;
    @Column(name = "TallaCm")
    private Double tallaCm;
    @Column(name = "Embarazo")
    private String embarazo;
}
