package bo.gob.presidencia.correspondencia.entities;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.Table;

import lombok.Data;

@Data
@Entity
@Table(name ="condicion_laboral", schema = "rrhh")
@Inheritance(strategy = InheritanceType.JOINED)
public class CondicionLaboral implements Serializable {
    
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_condicion_laboral")
    private Long idCondicionLaboral;
    @Column(length = 20, nullable = false)
    private String tipo;
    private Boolean estado;
}
