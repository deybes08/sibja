package bo.gob.bja.pbjaGerencial.entitiesDtos;

import java.io.Serializable;
import java.time.LocalDate;

import javax.persistence.Id;

import lombok.Data;

@Data
public class ControlesObservadosDTO implements Serializable {

	private static final long serialVersionUID = 1L;
	
	@Id
	private Long idCorresponsabilidad;
	private Long codigoTransferencia;
	private Long idTitular;    
	private Long idControl;        
	private String codigoControl;        
	private Integer monto;        
	private Integer idActivacion;     
	private String observacion;   
	private String descripcion;   
	private LocalDate fechaSolicitud;
	private String tipo;
}
