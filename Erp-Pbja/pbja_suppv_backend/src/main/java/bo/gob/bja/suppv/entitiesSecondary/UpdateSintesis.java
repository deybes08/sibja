package bo.gob.bja.suppv.entitiesSecondary;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.PrePersist;
import javax.persistence.PreUpdate;
import javax.persistence.Table;
import javax.servlet.http.HttpServletRequest;

import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import lombok.Data;

@Data
@Entity
@Table(name = "updateSintesis")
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
    @Column(name = "usuario")
    private String usuario;

    @PrePersist
    public void prePersist() {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.currentRequestAttributes())
                .getRequest();

        fechaRegistro = LocalDate.now();
        horaRegistro = LocalTime.now();
        usuario = request.getUserPrincipal().getName();
    }

    @PreUpdate
    public void preUpdate() {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.currentRequestAttributes())
                .getRequest();
        fechaRegistro = LocalDate.now();
        horaRegistro = LocalTime.now();
        usuario = request.getUserPrincipal().getName();
    }
}
