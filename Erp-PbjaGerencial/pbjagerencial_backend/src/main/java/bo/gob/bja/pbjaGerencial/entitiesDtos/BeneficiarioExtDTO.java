package bo.gob.bja.pbjaGerencial.entitiesDtos;

import java.io.Serializable;
import java.time.LocalDate;

import javax.persistence.Column;
import javax.persistence.Id;

import lombok.Data;

@Data
public class BeneficiarioExtDTO  implements Serializable{

	private static final long serialVersionUID = 1L;
	
	@Id  
    @Column(name = "Id")
    private Long id;    
    @Column(name = "NombreCompleto")
    private String nombreCompleto; 
    @Column(name = "DocumentoIdentidad")
    private String documentoIdentidad;
    @Column(name = "Expedido")
    private String expedido;
    @Column(name = "FechaNacimiento")
    private LocalDate  fechaNacimiento;
    @Column(name = "AbonoCuenta")
    private String abonoCuenta;
}
