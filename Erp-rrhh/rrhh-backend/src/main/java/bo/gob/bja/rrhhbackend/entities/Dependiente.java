package bo.gob.presidencia.rrhhbackend.entities;

import java.io.Serializable;
import java.time.LocalDate;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Data;


@Entity
@Table(name ="dependiente", schema = "rrhh")
@Data
public class Dependiente implements Serializable{
    
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_dependiente")
    private Long idDependiente;
    @Column(nullable = false, length = 200)
    private String nombres;
    @Column(nullable = false, length = 200)
    private String apellidos;
    @Column(nullable = false, length = 30)
    private String parentesco;
    @Column(name = "fecha_nacimiento", nullable = false)
    private LocalDate fechaNacimiento;
}
