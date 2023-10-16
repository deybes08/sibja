package bo.gob.bja.servicios.entitiesDtos;

import java.io.Serializable;
import java.time.LocalDate;

import javax.persistence.Column;

import lombok.Data;

@Data
public class DataBeneficiariaDTO implements Serializable{
    
    @Column(name = "fecha_nacimiento")
    private LocalDate fecha_nacimiento;
    @Column(name = "celular")
    private Integer celular;
    @Column(name = "telefono")
    private Integer telefono;
    @Column(name = "direccion")
    private String direccion;
}
