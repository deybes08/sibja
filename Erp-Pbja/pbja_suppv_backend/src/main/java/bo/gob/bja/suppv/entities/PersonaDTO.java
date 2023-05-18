package bo.gob.bja.suppv.entities;

import java.io.Serializable;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import lombok.Data;

@Data
@Entity
public class PersonaDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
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
    @Column(name = "tercer_apellido", length = 100)
    private String tercerApellido;
    private String extension;
}
