package bo.gob.bja.pbjaGerencial.entitiesSecondary;

import java.io.Serializable;
import java.time.LocalDateTime;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Data;

@Data
@Entity
@Table(name ="PresupuestoActivacion", schema = "dbo")
public class PresupuestoActivacion  implements Serializable{
	
    private static final long serialVersionUID = 1L;

    @Id
	private Integer Id;
	private Long IdDepartamento;
	private Integer Gestion;
	private LocalDateTime FechaRegistro;
	private Integer Presupuesto;
}
