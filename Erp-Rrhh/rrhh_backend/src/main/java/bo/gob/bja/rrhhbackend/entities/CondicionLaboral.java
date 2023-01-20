package bo.gob.bja.rrhhbackend.entities;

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
@Table(name ="condicion_laboral", schema = "rrhh")
@Inheritance(strategy = InheritanceType.JOINED)
public class CondicionLaboral implements Serializable {
    
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_condicion_laboral")
    private Long idCondicionLaboral;
    @Column(length = 20, nullable = false)
    private String tipo;
    private Boolean estado;
    @Column(length = 255, name = "ruta_respaldo", nullable = true)
    private String rutaResplado;

    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_file_personal" )
    private FilePersonal filePersonal;

    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idorganigramadetalle" )
    private OrganigramaDetalle organigramaDetalle;
    
    
    @Column(name = "fecha_ingreso")
    private LocalDate fechaIngreso;

    @Column(name = "fecha_registro")
    private LocalDate fechaRegistro;

    @Column(name = "fecha_recindir")
    private LocalDate fechaRecindir;

    @PrePersist
    public void prePersist() {
        fechaRegistro = LocalDate.now();
    }
}
