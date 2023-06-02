package bo.gob.bja.suppv.entities;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Data;

@Data
@Entity
@Table(name = "tipo_edad_gestacional", schema = "nucleo_bono")
public class TipoEdadGestacional implements Serializable{

	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_tipo_edad_gestacional")
	private Long idTipoEdadGestacional;
	@Column(name = "nombre_tipo", nullable = false)
	private String nombreTipo;
	@Column(nullable = false, length = 10)
	private String abreviatura;
	@Column(name = "archivo_respaldo")
	private String archivoRespaldo;
	@Column(nullable = false, length = 20)
	private String estado;
}
