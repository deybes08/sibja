package bo.gob.presidencia.registrarSistema.entities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.io.Serializable;
import java.util.List;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;

import lombok.Data;

@Entity
@Table(name ="permiso", schema = "seguridad")
@Data
public class Permiso implements Serializable{
    
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idpermiso;
    private String nombre;
    private String descripcion;
    private String observacion;

    @JsonIgnoreProperties(value = {"hibernateLazyInitializer", "handler"}, allowSetters = true)
    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(name = "permisorol", schema = "seguridad", 
    joinColumns = @JoinColumn(name="idpermiso"),
    inverseJoinColumns = @JoinColumn(name="idrol"),
    uniqueConstraints = {@UniqueConstraint(columnNames = {"idpermiso","idrol"})})
    private List<Rol> rols;
    
}