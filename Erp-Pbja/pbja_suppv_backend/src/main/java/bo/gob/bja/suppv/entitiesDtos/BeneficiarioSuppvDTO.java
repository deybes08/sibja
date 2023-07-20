package bo.gob.bja.suppv.entitiesDtos;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.ElementCollection;
import javax.persistence.Id;
import javax.persistence.PrePersist;

import lombok.Data;

@Data
public class BeneficiarioSuppvDTO  implements Serializable{
	
	private static final long serialVersionUID = 1L;
	
	@Id
	private Long idMadre;
	@Column(name =  "NombreCompleto")
	private String nombreCompleto; 
	private String documentoIdentidad;
	private LocalDate fechaNacimiento;
	private Integer embarazos;
	private String formulariosPendientes;
	private Long idestablecimiento;
	private String codigo;
	
    @ElementCollection(targetClass=FormularioSuppvDTO.class)
	private List<FormularioSuppvDTO> formularios;

    @PrePersist
    public void prePersist() {
    	formularios = new ArrayList<>();
    }
}
