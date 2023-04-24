package bo.gob.bja.suppv.entities;

import java.io.Serializable;
import java.time.LocalDate;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.PrePersist;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;

@Entity
@Table(name ="subsidio", schema = "subsidio")
@Data
public class Subsidio implements Serializable{
    
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_subsidio")
    private Long idSubsidio;
    
    @Column(name = "fecha_habilitacion")
    private LocalDate fechaHabilitacion;
    
    @Column(name = "fecha_conclusion")
    private LocalDate fechaConclusion;
    
    private Boolean estado;
    @Column(name = "subsidio_completo")
    private Boolean subsidioCompleto;

    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY)	
    @JoinColumn(name = "idInscripcion")
    private Embarazo embarazo;

    @Column(name = "id_corresponsabilidad_migrado")
    private Long idCorresponsabilidadMigrado;

    @Column(name = "id_madre_suppv_migrado")
    private Long idMadreSuppvMigrado;
    
    @Column(name = "numero_formulario_suppv")
    private String numeroFormularioSuppv;
    
    @Column(name = "motivo_finalizacion")
    private String motivoFinalizacion;
    
    @Column(name = "estado_subsidio")
    private String estadoSubsidio;
    
    @PrePersist
    public void prePersist() {
        subsidioCompleto = false;
        estadoSubsidio = "ACTIVO";
    }
    
    
}
