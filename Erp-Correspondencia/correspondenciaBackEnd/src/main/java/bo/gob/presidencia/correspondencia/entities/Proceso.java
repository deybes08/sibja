package bo.gob.presidencia.correspondencia.entities;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Data;

@Entity
@Table(name="proceso", schema = "correspondencia")
@Data
public class Proceso implements Serializable{
    
    private static final long serialVersionUID = 1L;
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idProceso;
    @Column(length = 150, nullable = false)
    private String proceso;
    @Column(length = 15, nullable = false)
    private String estado;
    @Column(name = "estado_registro")
    private Boolean estadoRegistro;
}
