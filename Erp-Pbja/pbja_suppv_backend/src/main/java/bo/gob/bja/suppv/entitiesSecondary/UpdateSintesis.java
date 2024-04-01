package bo.gob.bja.suppv.entitiesSecondary;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.PrePersist;
import javax.persistence.PreUpdate;

import lombok.Data;

@Data
@Entity
public class UpdateSintesis implements Serializable{
    
    private static final long serialVersionUID = 1L;
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_update_sintesis")
    private Long idUpdateSintesis;
    @Column(name = "id_beneficiaria")
	private Long idBeneficiaria;
    @Column(name = "fecha_registro")
	private LocalDate fechaRegistro;
    @Column(name = "hora_registro")
	private LocalTime horaRegistro;
    @Column(name = "generado")
	private Integer generado;

    @PrePersist
    public void prePersist() {
        fechaRegistro = LocalDate.now();
        horaRegistro = LocalTime.now();
    }

    @PreUpdate
    public void preUpdate() {
        fechaRegistro = LocalDate.now();
        horaRegistro = LocalTime.now();
    }
}
