package bo.gob.bja.registrarSistema.entities;

import java.io.Serializable;
import java.time.LocalDate;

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
@Table(name ="asignacion_redsalud_centrosalud", schema = "nucleo")
@Data
public class AsignacionRedsaludCentrosalud implements Serializable{
    
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idAsignacionRedsaludCentrosalud;
    private LocalDate fechaRegistro;
    private Boolean estado;

    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idCentroSalud" )
    private CentroSalud centroSalud;

    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idRedSalud" )
    private RedSalud redSalud;

    @PrePersist
    public void prePersist() {
        fechaRegistro = LocalDate.now();
    }
}
