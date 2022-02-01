package bo.gob.presidencia.rrhhbackend.entities;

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

@Entity
@Table(name ="cas", schema = "rrhh")
@Data
public class Cas implements Serializable{
    
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_cas")
    private Long idCas;
    @Column(name = "nro_tramite", nullable = false)
    private Integer nroTramite;
    @Column(nullable = false)
    private Integer anio;
    @Column(nullable = false)
    private Integer dias;
    @Column(nullable = false)
    private Integer mes;
    private Boolean estado;
    @Column(nullable = false)
    private String codigo;
    @Column(nullable = false)
    private LocalDate fechaTramite;

    @JsonIgnoreProperties({ "hibernateLazyInitializer", "handler" })
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idFilePersonal")
	private FilePersonal filePersonal;
}
