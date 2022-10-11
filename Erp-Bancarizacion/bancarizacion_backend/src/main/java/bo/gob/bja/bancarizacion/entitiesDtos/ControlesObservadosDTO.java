package bo.gob.bja.bancarizacion.entitiesDtos;

import java.io.Serializable;
import java.time.LocalDate;

import javax.persistence.Column;
import javax.persistence.Id;

import lombok.Data;

@Data
public class ControlesObservadosDTO implements Serializable {

	private static final long serialVersionUID = 1L;
	
	@Id
	private Long codigoTransferencia;
	private Long idTitular;    
	private String codigoControl;        
	private Integer monto;        
	private Integer idActivacion;    
	private LocalDate fechaSolicitud;       
	private String observacion;   
	private String descripcion;   
}
