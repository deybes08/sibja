package bo.gob.pbja.subsidio.entities;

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
@Table(name = "suspencion_subsidio", schema = "subsidio")
public class SuspencionSubsidio implements Serializable{
    
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_suspencion_subsidio")
    private Long idSuspencionSubsidio;
    @Column(name = "fecha_suspencion")
    private LocalDate fechaSuspencion;
    @Column(name = "comprobante_causal")
    private String comprobanteCausal;

    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idSubsidio")
    private Subsidio subsidio;
}
