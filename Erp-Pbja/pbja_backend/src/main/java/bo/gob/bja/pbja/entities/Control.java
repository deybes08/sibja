package bo.gob.bja.pbja.entities;

import java.io.Serializable;
import java.time.LocalDate;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.PrePersist;
import javax.persistence.Table;

import lombok.Data;

@Data
@Entity
@Table(name = "control", schema = "nucleo_bono")
@Inheritance(strategy = InheritanceType.JOINED)
public class Control implements Serializable{

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_control")
    private Long idControl;
    @Column(name = "fecha_registro")
    private LocalDate fechaRegistro;
    @Column(name = "fecha_control")
    private LocalDate fechaControl;
    @Column(name = "fecha_programada")
    private LocalDate fecha_programada;
    @Column(name = "observaciones")
    private String observaciones;
    private float talla;
    private float peso;
    @Column(name = "numero_control")
    private Integer numeroControl;
    @Column(name = "estado_pago")
    private Integer estadoPago;

    @PrePersist
    public void prePersist() {
        fechaRegistro = LocalDate.now();
    }
}
