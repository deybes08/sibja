package bo.gob.presidencia.rrhhbackend.entities;

import java.io.Serializable;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;

@Entity
@Table(name ="tipo_horario", schema = "rrhh")
@Data
public class TipoHorario implements Serializable{
    
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_tipo_horario")
    private Long idTipoHorario;
    @Column(length = 100, nullable = false)
    private String descripcion;
    @Column(nullable = false)
    private Boolean lunes;
    @Column(nullable = false)
    private Boolean martes;
    @Column(nullable = false)
    private Boolean miercoles;
    @Column(nullable = false)
    private Boolean jueves;
    @Column(nullable = false)
    private Boolean viernes;
    @Column(nullable = false)
    private Boolean sabado;
    @Column(nullable = false)
    private Boolean domingo;
    @Column(nullable = false)
    private Boolean estadoTipoHorario;
    @Column(nullable = false)
    private Integer duracionMinutos;

    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idTipoTolerancia")
    private TipoTolerancia tipoTolerancia;

    @JsonIgnoreProperties(value={"tipoHorario", "hibernateLazyInitializer", "handler"}, allowSetters=true)
	@OneToMany(fetch = FetchType.LAZY, mappedBy = "tipoHorario", cascade = CascadeType.ALL)
	private List<TipoHorario> tipoHorario;

}
