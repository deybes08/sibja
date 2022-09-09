package bo.gob.bja.pbjaGerencial.entitiesSecondary;

import java.io.Serializable;
import java.time.LocalDate;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;

import lombok.Data;

@Data
@Entity
public class ControlesBeneficiarioDTO implements Serializable {

	private static final long serialVersionUID = 1L;
	
	@Id
	private Long codigoTransferencia;
    @Column(name = "IdTitular")
	private Long idTitular;    
    @Column(name = "IdControl")
	private Long idControl;    
    @Column(name = "CodigoControl")
	private String codigoControl;
    @Column(name = "Monto")
	private Integer monto;        
    @Column(name = "FechaSolicitud")
	private LocalDate fechaSolicitud;       
    @Column(name = "FechaPago")
	private LocalDate fechaPago;     
    @Column(name = "IdActivacion")
	private Integer idActivacion;       
    }
