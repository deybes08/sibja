package bo.gob.bja.pbjaGerencial.entities;

import java.io.Serializable;

import javax.persistence.Id;

import lombok.Data;

@Data
public class GestionSuppvDTO  implements Serializable{

	private static final long serialVersionUID = 1L;
	
	@Id
	private Long nroformulario;
	private String gestion;
}
