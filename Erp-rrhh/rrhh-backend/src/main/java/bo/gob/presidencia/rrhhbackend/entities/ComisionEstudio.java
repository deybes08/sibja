package bo.gob.presidencia.rrhhbackend.entities;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

import lombok.Data;

@Entity
@Table(name ="comision_estudio", schema = "rrhh")
@Data
public class ComisionEstudio extends Justificacion{
    
    @Column(length = 50, nullable = false)
    private String institucion;
    @Column(length = 50, nullable = false)
    private String pais;
    @Column(length = 255)
    private String invitacion;
    @Column(length = 255)
    private String cite;
    @Column(length = 255)
    private String adjunto;
}
