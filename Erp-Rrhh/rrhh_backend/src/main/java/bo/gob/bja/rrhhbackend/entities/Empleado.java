package bo.gob.bja.rrhhbackend.entities;

import java.time.LocalDate;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.DiscriminatorColumn;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;

@Entity
@Table(name ="empleado", schema = "rrhh")
@DiscriminatorValue("EMPLEADO")
@DiscriminatorColumn(name="type_class")
@Data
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
    @Column(length = 25)
    private String type_class;

    @JsonIgnoreProperties(value={"empleado", "hibernateLazyInitializer", "handler"}, allowSetters=true)
	@OneToOne(fetch = FetchType.LAZY, mappedBy = "empleado", cascade = CascadeType.ALL)
    private FilePersonal filePersonal;

    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idOficina")
    private Oficina oficina;
}
