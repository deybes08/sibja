package bo.gob.pbja.subsidio.entities;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.DiscriminatorColumn;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.Table;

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
    @Column(length = 25)
    private String type_class;
}