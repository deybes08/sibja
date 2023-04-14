package bo.gob.bja.suppv22.entities;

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
@Table(name = "entidad_bancaria", schema = "nucleo_bono")
public class EntidadBancaria implements Serializable{
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_entidad_bancaria", nullable = false)
    private Long idEntidadBancaria;
    private String descripcionEntidadBancaria;
    private Boolean estado;
    

}
