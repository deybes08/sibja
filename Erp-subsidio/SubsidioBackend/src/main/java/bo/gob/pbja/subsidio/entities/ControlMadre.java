package bo.gob.pbja.subsidio.entities;

import javax.persistence.Entity;
import javax.persistence.Table;

import lombok.Data;

@Data
@Entity
@Table(name ="control_madre", schema = "nucleo_bono")
public class ControlMadre extends Control{
    
}
