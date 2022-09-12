package bo.gob.bja.buzon.entities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.io.Serializable;
import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.JoinColumn;
import javax.persistence.Lob;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import lombok.Data;

@Data
@Entity
@Table(name = "reclamo", schema = "buzon")
@Inheritance(strategy = InheritanceType.JOINED)
public class Reclamo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_reclamo", nullable = false)
    private Long idReclamo;
    @Temporal(javax.persistence.TemporalType.TIMESTAMP)
    private Date fecharegistro;

    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idBeneficiario")
    private Beneficiario beneficiario;

    @Column(name = "id_usuario", nullable = false)
    private int idUsuario;
    
    @Column(name = "motivo" ,length = 1000)
    private String motivo;
    
    @Column(name = "atencion" ,length = 1000)
    private String atencion;
    
    @Temporal(javax.persistence.TemporalType.TIMESTAMP)
    private Date fechaatencion;
    @Column(name = "ruta_respaldo", nullable = false, length = 255)
    private String rutarespaldo;

}
