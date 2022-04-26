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
@Table(name ="familia", schema = "nucleo_bono")
public class Familia implements Serializable{
	
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_familia")
    private Long idFamilia;
    private Boolean estado;
    @Column(name = "nombre_familia", length = 40)
    private String nombreFamilia;
    @Column(length = 80)
    private String direccion;
    @Column(length = 100)
    private String observacion;
    
    


}
