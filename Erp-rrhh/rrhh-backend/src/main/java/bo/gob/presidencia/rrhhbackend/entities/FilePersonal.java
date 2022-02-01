package bo.gob.presidencia.rrhhbackend.entities;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.PrePersist;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;

@Entity
@Table(name ="file_personal", schema = "rrhh")
@Data
public class FilePersonal implements Serializable{
    
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_file_personal")
    private Long idFilePersonal;
    private LocalDate fechaCreacion;

    @JsonIgnoreProperties(value={"filePersonal", "hibernateLazyInitializer", "handler"}, allowSetters=true)
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idpersona")
    private Empleado empleado;

    @PrePersist
    public void prePersist() {
        fechaCreacion = LocalDate.now();
    }
}
