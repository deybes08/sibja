package bo.gob.bja.rrhhbackend.entities;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Data;

@Entity
@Table(name="centro_formacion", schema = "rrhh")
@Data
public class CentroFormacion implements Serializable{
    
    private static final long serialVersionUID = 1L;
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_centro_formacion")
    private Long idCentroFormacion;
    @Column(name = "centro_formacion")
    private String centroFormacion;
    private String pais;
    private String ciudad;
}
