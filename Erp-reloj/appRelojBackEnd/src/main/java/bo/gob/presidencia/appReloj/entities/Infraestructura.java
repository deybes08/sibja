package bo.gob.presidencia.appReloj.entities;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.CascadeType;
import javax.persistence.ManyToOne;
import lombok.Data;

@Entity
@Table(name ="infraestructura", schema = "rrhh")
@Data
public class Infraestructura implements Serializable{
    
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idInfraestructura;
    @Column(length = 100, nullable = false)
    private String descripcion;

    private Long latitud;
    private Long longitud;

    
}
