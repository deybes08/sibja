package bo.gob.bja.pbja.entities;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

import lombok.Data;

@Data
@Entity
@Table(name ="control_menor", schema = "nucleo_bono")
public class ControlMenor extends Control{
	
	private static final long serialVersionUID = 1L;
	
    @Column(name = "desnutricion_aguda", length = 10)
	private String desnutricionAguda;
    @Column(name = "desnutricion_cronica", length = 10)
	private String desnutricionCronica;
	
	

}
