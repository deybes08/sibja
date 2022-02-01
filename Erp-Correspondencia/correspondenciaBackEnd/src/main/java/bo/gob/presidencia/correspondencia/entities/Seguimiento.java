package bo.gob.presidencia.correspondencia.entities;

import java.io.Serializable;
import java.time.LocalDateTime;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;

@Entity
@Table(name="seguimiento", schema = "correspondencia")
@Data
public class Seguimiento implements Serializable{
    
    private static final long serialVersionUID = 1L;
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idSeguimiento;
    private Boolean original;
    private LocalDateTime fechaHoraRemitida;
    private LocalDateTime fechaHoraRecepcionada;

    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idEstado")
    private Estado estado;

    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idHojaDeRuta")
    private HojaDeRuta hojaDeRuta;

    @JsonIgnoreProperties(value={"seguimiento", "hibernateLazyInitializer", "handler"}, allowSetters=true)
	@OneToOne(fetch = FetchType.LAZY, mappedBy = "seguimiento", cascade = CascadeType.ALL)
    private Archivado archivado;
}
