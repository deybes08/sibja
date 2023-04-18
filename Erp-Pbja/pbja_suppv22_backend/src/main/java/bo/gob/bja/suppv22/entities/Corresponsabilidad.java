package bo.gob.bja.suppv22.entities;

import java.io.Serializable;
import java.time.LocalDate;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.Table;

import lombok.Data;

@Data
@Entity
@Table(name = "corresponsabilidad", schema = "nucleo_bono")
@Inheritance(strategy = InheritanceType.JOINED)
public class Corresponsabilidad implements Serializable{

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_corresponsabilidad")
    private Long idCorresponsabilidad;
    @Column(name = "fecha_registro")
    private LocalDate fechaRegistro;
    @Column(name = "fecha_control")
    private LocalDate fechaControl;
    private Float peso;
    @Column(name = "numero_control")
    private Integer numeroControl;
    @Column(name = "estado_corresponsabilidad")
    private String estadoCorresponsalbidad;
}
