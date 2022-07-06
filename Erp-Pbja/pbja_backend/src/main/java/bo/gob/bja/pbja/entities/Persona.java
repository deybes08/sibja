package bo.gob.bja.pbja.entities;

import java.io.Serializable;
import java.time.LocalDate;

import javax.persistence.Column;
import javax.persistence.DiscriminatorColumn;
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
@DiscriminatorColumn(name="type_class")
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
    @Column(name = "segundo_apellido", nullable = false, length = 100)
    private String segundoApellido;
    @Column(name = "correo_electronico", nullable = false, length = 100)
    private String correoElectronico;
    @Column (length = 200)
    private String foto;
    @Column(length = 8)
    private Integer telefono;
    @Column (length = 8)
    private Integer celular;
    @Column (length = 150)
    private String direccion;
    @Column(name = "fecha_nacimiento", nullable = false)
    private LocalDate fechaNacimiento;
    @Column(name = "tipo_sangre", nullable = false, length = 10)
    private String tipoSangre;
    @Column(nullable = false, length =4)
    private String extension;

    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_Genero")
    private Genero genero;

    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_tipo_documento")
    private TipoDocumento tipoDocumento;

    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_TipoDocumentoSegip")
    private TipoDocumentoSegip tipoDocumentoSegip;
}