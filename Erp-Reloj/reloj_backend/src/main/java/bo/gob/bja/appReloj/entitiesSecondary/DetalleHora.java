package bo.gob.bja.appReloj.entitiesSecondary;

import java.io.Serializable;
import java.time.LocalTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;

@Data
@Entity
@Table(name = "detalle_hora", schema = "public")
public class DetalleHora implements Serializable{
    
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_detalle_hora")
    private Long idDetalleHora;
    @Column(name = "tipo")
    private String tipo;
    @Column(name = "hora_entrada")
    private LocalTime horaEntrada;
    @Column(name = "hora_salida")
    private LocalTime horaSalida;
    @Column(name = "hora_inicio_entrada")
    private LocalTime horaInicioEntrada;
    @Column(name = "hora_fin_entrada")
    private LocalTime horaFinEntrada;
    @Column(name = "hora_inicio_salida")
    private LocalTime horaInicioSalida;
    @Column(name = "hora_fin_salida")
    private LocalTime horaFinSalida;
    @Column(name = "tolerancia")
    private Integer tolerancia;

    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_horario_ingreso")
    private HoraIngreso horaIngreso;
}
