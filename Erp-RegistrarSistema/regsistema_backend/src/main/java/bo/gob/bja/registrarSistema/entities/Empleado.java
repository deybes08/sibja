package bo.gob.bja.registrarSistema.entities;

import java.time.LocalDate;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.Table;

import lombok.Data;

@Data
@Entity
@Table(name = "empleado", schema = "rrhh")
@Inheritance(strategy = InheritanceType.JOINED)
public class Empleado extends Persona{
    
    @Column(length = 8)
    private Integer telefono;
    @Column (length = 8)
    private Integer celular;
    @Column (length = 150)
    private String direccion;
    @Column(name = "fecha_nacimiento", nullable = false)
    private LocalDate fechaNacimiento;
    @Column(name = "tipo_sangre", nullable = false, length = 10)
    private String tipoSangre;
    @Column(nullable = false, length =4)
    private String extension;
    @Column(unique = true, nullable = false, length = 20)
    private Integer codigo;

}

