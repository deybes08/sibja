package bo.gob.bja.rrhhbackend.entities;

import java.time.LocalDate;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

import lombok.Data;

@Entity
@Table(name ="planta", schema = "rrhh")
@Data
public class Planta extends CondicionLaboral{
    
    @Column(name = "fecha_finalizacion")
    private LocalDate fechaFinalizacion;
    
    
}
