package bo.gob.bja.suppv.entities;

import javax.persistence.Entity;
import javax.persistence.Table;

import lombok.Data;

@Data
@Entity
@Table(name = "causa", schema = "subsidio")
public class Causa extends Parametricas {
    
    private String tipo;
}
