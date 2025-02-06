package bo.gob.bja.appReloj.entitiesSecondary;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Data;

@Data
@Entity
@Table(name = "justificativo", schema = "public")
public class Justificativo implements Serializable{
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_justificativo")
    private Long idJustificativLong;
    @Column(name = "fecha_licencia")
    private LocalDate fechaLicencia;
    @Column(name = "hora_inicio")
    private LocalTime horaInicio;
    @Column(name = "hora_fin")
    private LocalTime horaFin;
    @Column(name = "dia")
    private Boolean dia;
    @Column(name = "estado")
    private String estado;
    @Column(name = "id")
    private PersonnelEmployee personnelEmployee;
}
