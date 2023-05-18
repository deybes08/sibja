package bo.gob.bja.suppv.entities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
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
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.PrePersist;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;
import lombok.Data;

@Entity
@Table(name = "usuario", schema = "seguridad")
@Data
public class Usuario implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idusuario;

    @JsonIgnoreProperties(value = {"usuario", "hibernateLazyInitializer", "handler"}, allowSetters = true)
    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "idpersona")
    private Persona persona;

    @Column(unique = true, length = 40)
    private String usuario;
    @Column(length = 70)
    private String clave;
    private Boolean activo;

    private LocalDate fecharegistro;

//    @JsonIgnoreProperties(value = {"hibernateLazyInitializer", "handler"}, allowSetters = true)
//    @ManyToMany(fetch = FetchType.LAZY)
//    @JoinTable(name = "usuariopermiso", schema = "seguridad",
//            joinColumns = @JoinColumn(name = "idusuario"),
//            inverseJoinColumns = @JoinColumn(name = "idpermiso"),
//            uniqueConstraints = {
//                @UniqueConstraint(columnNames = {"idusuario", "idpermiso"})})
//    private List<Permiso> permisos;
//
//    @JsonIgnoreProperties(value = {"usuario", "hibernateLazyInitializer", "handler"}, allowSetters = true)
//    @OneToMany(fetch = FetchType.LAZY, mappedBy = "usuario", cascade = CascadeType.ALL)
//    private List<UsuarioDepartamento> usuarioDepartamentos;

    @PrePersist
    public void prePersist() {
        fecharegistro = LocalDate.now();
    }
}
