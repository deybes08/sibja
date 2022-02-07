package bo.gob.presidencia.registrarSistema.entities;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.PrePersist;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;

@Entity
@Table(name ="rol", schema = "seguridad")
@Data
public class Rol implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idrol;
    @Column(length = 100)
    private String rol;
    private LocalDate fecharegistro;
    @Column(length = 225)
    private String descripcion;
    private Boolean estado;

    @JsonIgnoreProperties(value = {"hibernateLazyInitializer", "handler"}, allowSetters = true)
    @ManyToMany(fetch = FetchType.LAZY )
    @JoinTable(name = "rolsubmenu", schema = "seguridad", 
    joinColumns = @JoinColumn(name="idrol"),
    inverseJoinColumns = @JoinColumn(name="idsubmenu"),
    uniqueConstraints = {@UniqueConstraint(columnNames = {"idrol","idsubmenu"})})
    private List<SubMenu> subMenus;      

    @PrePersist
    public void prePersist() {
        fecharegistro = LocalDate.now();
    }
}
