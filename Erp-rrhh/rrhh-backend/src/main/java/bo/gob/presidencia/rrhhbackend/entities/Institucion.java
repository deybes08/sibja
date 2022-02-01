package bo.gob.presidencia.rrhhbackend.entities;

import java.io.Serializable;
import javax.persistence.Entity;
import javax.persistence.Table;
import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import lombok.Data;

@Entity
@Table(name ="institucion", schema = "rrhh")
@Data
public class Institucion implements Serializable{

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_institucion")
    private Long idInstitucion;
    @Column(length = 50, nullable = false)
    private String institucion;
    private String pais;
    @Column(length = 50, nullable = false)
    private String ciudad;
}