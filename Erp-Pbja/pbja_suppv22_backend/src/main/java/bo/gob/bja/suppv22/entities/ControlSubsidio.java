package bo.gob.bja.suppv22.entities;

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
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;

@Data
@Entity
@Table(name = "control_subsidio", schema = "subsidio")
public class ControlSubsidio implements Serializable{
    
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_control_subsidio")
    private Long idControlSubsidio;
    
    @Column(name = "fecha_control")
    private LocalDate fechaControl;
    @Column(name = "primera_habilitacion")
    private boolean primeraHabilitacion;
    @Column(name = "estado_control_subsidio")
    private String estadoControlSubsidio;
    @Column(name = "estado")
    private boolean estado;

    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idSubsidio")
    private Subsidio subsidio;

    public boolean getPrimeraHabilitacion() {
        return primeraHabilitacion;
    }

    public boolean getEstado() {
        return estado;
    }    
}
