package bo.gob.bja.suppv.entities;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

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
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;

@Data
@Entity
@Table(name = "persona", schema = "nucleo")
@Inheritance(strategy = InheritanceType.JOINED)
public class Persona implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idpersona;
    @Column(name = "nro_documento", nullable = false, length = 100)
    private String nroDocumento;
    @Column(length = 5)
    private String complemento;
    @Column(nullable = false, length = 100)
    private String nombres;
    @Column(name = "primer_apellido", nullable = false, length = 100)
    private String primerApellido;
    @Column(name = "segundo_apellido", length = 100)
    private String segundoApellido;
    @Column(name = "tercer_apellido", length = 100)
    private String tercerApellido;
    @Column(name = "correo_electronico", nullable = true, length = 100)
    private String correoElectronico;
    @Column(length = 200)
    private String foto;
    @Column(length = 8)
    private Integer telefono;
    @Column(length = 8)
    private Integer celular;
    @Column(length = 150)
    private String direccion;
    @Column(name = "fecha_nacimiento", nullable = false)
    private LocalDate fechaNacimiento;
    @Column(name = "tipo_sangre", nullable = true, length = 10)
    private String tipoSangre;
    @Column(nullable = true, length = 4)
    private String extension;

    @JsonIgnoreProperties({ "hibernateLazyInitializer", "handler" })
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_Genero")
    private Genero genero;

    @JsonIgnoreProperties({ "hibernateLazyInitializer", "handler" })
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_tipo_documento")
    private TipoDocumento tipoDocumento;

    private String type_class;

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Persona persona = (Persona) obj;
        return Objects.equals(nroDocumento, persona.nroDocumento) &&
                Objects.equals(complemento, persona.complemento) &&
                fechaNacimiento.isEqual(persona.fechaNacimiento) &&
                Objects.equals(extension, persona.extension) &&
                tipoDocumento.getIdTipoDocumento() == persona.tipoDocumento.getIdTipoDocumento();

    }

    @Override
    public int hashCode() {
        return Objects.hash(nroDocumento, complemento, fechaNacimiento, extension, tipoDocumento.getIdTipoDocumento());
    }
}
