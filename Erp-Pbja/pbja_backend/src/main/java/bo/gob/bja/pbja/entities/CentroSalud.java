package bo.gob.bja.pbja.entities;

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
@Table(name ="centro_atencion", schema = "nucleo")
public class CentroSalud implements Serializable{

	private static final long serialVersionUID = 1L;
	
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="id_centro_salud")
	private Integer idCentroSalud;
	@Column(name="nombre_centro_salud", length = 50)
	private String nombreCentroSalud;
	private Boolean estado;
	@Column(length = 15)
	private String Codigo;
	@Column(length = 15)
	private Integer telefono;
	@Column(length = 50)
	private String direccion;
}
