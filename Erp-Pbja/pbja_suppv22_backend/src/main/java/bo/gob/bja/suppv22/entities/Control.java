package bo.gob.bja.suppv22.entities;

import java.io.Serializable;
import java.time.LocalDate;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.PrePersist;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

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
    
	@JsonIgnoreProperties({ "hibernateLazyInitializer", "handler" })
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "id_trabajo_centro_salud")
    private TrabajoCentroSalud trabajoCentroSalud;

    @PrePersist
    public void prePersist() {
        fechaRegistro = LocalDate.now();
    }
}
