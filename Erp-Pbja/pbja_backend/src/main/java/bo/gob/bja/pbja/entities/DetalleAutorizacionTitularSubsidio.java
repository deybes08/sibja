package bo.gob.bja.pbja.entities;

import java.io.Serializable;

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
@Table(name = "detalle_autorizacion_titular_subsidio", schema = "subsidio")
public class DetalleAutorizacionTitularSubsidio implements Serializable {
    
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_detalle_autorizacion_titular_subsidio")
    private Long idDetalleAutorizacionTitularSubsidio;

    @JsonIgnoreProperties({ "hibernateLazyInitializer", "handler" })
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "id_parametrica")
    private CausaAutorizacionSubsidio causaAutorizacionSubsidio;
	                                                                                                                                                                                      
	@JsonIgnoreProperties({ "hibernateLazyInitializer", "handler" })
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "id_parentesco")
    private Parentesco parentesco;

    @JsonIgnoreProperties({ "hibernateLazyInitializer", "handler" })
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "id_asignacion_titular_suppv")
    private AsignacionTitularSuppv asignacionTitularSuppv;

    private Boolean estado;
}
