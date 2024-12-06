package bo.gob.bja.appReloj.entitiesSecondary;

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
@Table(name = "horario_ingreso", schema = "public")
public class HoraIngreso implements Serializable{
    
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_horario_ingreso")
    private Long idHorarioIngreso;
    @Column(name = "descripcion")
    private String descripcion;
    @Column(name = "estado")
    private String estado;
}
