package bo.gob.pbja.subsidio.entities;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Data;

@Data
@Entity
@Table(name = "convenio_sedem", schema = "subsidio")
public class ConvenioSedem implements Serializable{
    
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_conveni_sedem")
    private Long idConvenioSedem;
    @Column(name = "descripcion_convenio")
    private String descripcionConvenio;
    private Boolean estado;
}
