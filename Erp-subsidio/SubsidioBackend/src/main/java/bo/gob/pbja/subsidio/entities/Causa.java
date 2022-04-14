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
@Table(name = "causa", schema = "subsidio")
public class Causa implements Serializable {
    
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_causa")
    private Long idCausa;
    @Column(name = "descripcion_causa")
    private String descripcionCausa;
    private Boolean estado;
}
