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
    @Column(name = "IdTitular")
	private Long idTitular;    
    @Column(name = "CodigoControl")
	private String codigoControl;        
    @Column(name = "Monto")
	private Integer monto;        
    @Column(name = "IdActivacion")
	private Integer idActivacion;    
    @Column(name = "FechaSolicitud")
	private LocalDate fechaSolicitud;       
	private String observacion;   
    @Column(name = "Descripcion")
	private String descripcion;   
}
