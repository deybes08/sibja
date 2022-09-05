package bo.gob.bja.pbja.entities;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import lombok.Data;

@Data
@Entity
@Table(name = "reclamo", schema = "nucleo_bono")
public class Reclamo implements Serializable{
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_reclamo", nullable = false)
    private Long idReclamo;
    @Temporal(javax.persistence.TemporalType.TIMESTAMP)
    private Date fecharegistro;
    @Column(name = "id_entidad_financiera", nullable = false)
    private Integer idEntidadFinanciera;
    @Column(name = "id_persona", nullable = false)
    private Integer idPersona;
    @Column(name = "id_punto_sedem", nullable = false)
    private Integer idPuntoSedem;
    @Column(name = "id_usuario", nullable = false)
    private Integer idUsuario;
    private String motivo;
    private Integer tipo;
}

