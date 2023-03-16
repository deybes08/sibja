package bo.gob.bja.suppv22.entities;

import java.io.Serializable;
import java.time.LocalDate;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Data;

@Data
@Entity
@Table(name ="trabajoCentroSalud", schema = "rrhh")
public class TrabajoCentroSalud implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_trabajo_centro_salud")
    private Integer idTrabajoCentroSalud;
    @Column(name = "fecha_inicio")
    private LocalDate fechaInicio;
    @Column(name = "fecha_culminacion")
    private LocalDate fechaCulminacion;
    private Boolean base;
    private Boolean estado;
}
