package bo.gob.bja.pbja.entities;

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
@Table(name = "parentesco", schema = "nucleo_bono")
public class Parentesco implements Serializable{

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_parentesco")
    private Long IdParentesco;
    @Column(name = "descripcion_parentesco")
    private String descripcionParentesco;
    private Boolean estado;
}
