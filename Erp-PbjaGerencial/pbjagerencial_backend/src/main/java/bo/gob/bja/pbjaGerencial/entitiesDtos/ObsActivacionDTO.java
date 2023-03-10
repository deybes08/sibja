package bo.gob.bja.pbjaGerencial.entitiesDtos;

import java.io.Serializable;

import javax.persistence.Id;

import lombok.Data;

@Data
public class ObsActivacionDTO   implements Serializable{

	private static final long serialVersionUID = 1L;
	
	@Id
	private String observacion;
	private String descripcion;
	private String tipo;
}
