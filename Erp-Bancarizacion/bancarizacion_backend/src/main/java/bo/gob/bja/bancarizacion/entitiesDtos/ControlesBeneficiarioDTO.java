package bo.gob.bja.bancarizacion.entitiesDtos;

import java.io.Serializable;
import java.time.LocalDate;

import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.PrePersist;

import lombok.Data;

@Data
public class ControlesBeneficiarioDTO implements Serializable {

	private static final long serialVersionUID = 1L;
	
	@Id
	private Long codigoTransferencia;
	private Long idTitular;    
	private Long idControl;    
	private String codigoControl;
	private Integer monto;        
	private LocalDate fechaSolicitud;       
	private LocalDate fechaPago;     
	private Integer idActivacion;
	private String tipoPago;
    
    }
