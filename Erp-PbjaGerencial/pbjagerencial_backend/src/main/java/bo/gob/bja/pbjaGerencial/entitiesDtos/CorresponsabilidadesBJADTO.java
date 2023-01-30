package bo.gob.bja.pbjaGerencial.entitiesDtos;

import java.io.Serializable;
import java.time.LocalDate;

import javax.persistence.Id;

import lombok.Data;

@Data
public class CorresponsabilidadesBJADTO  implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id  
    private Long idCorresponsabilidad;       
    private String nombreCompleto;    
    private String tipo;     
	private String codigoControl;
	private Integer monto;        
	private LocalDate fechaSolicitud;   
	private LocalDate fechaPago;    
	private String tipoPago;
}
