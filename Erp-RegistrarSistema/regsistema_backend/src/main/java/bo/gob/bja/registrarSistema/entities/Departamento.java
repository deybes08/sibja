package bo.gob.bja.registrarSistema.entities;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Data;

@Entity
@Table(name ="departamento", schema = "nucleo")
@Data
public class Departamento implements Serializable{

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_departamento")
    private Long idDepartamento;
    private Boolean estado;
    private String descripcion;
    private String codigo;
    @Column(length = 20, nullable = true)
    private String latitud;
    @Column(length = 20, nullable = true)
    private String longitud;
    private Integer zoom;
    //agregado de sqlserver bjacentral
    private Long id_antiguo;
}