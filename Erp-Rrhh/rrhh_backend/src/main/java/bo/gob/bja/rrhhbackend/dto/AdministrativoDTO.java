package bo.gob.bja.rrhhbackend.dto;

import java.io.Serializable;
import java.time.LocalDate;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import lombok.Data;

@Data
@Entity
public class AdministrativoDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    private Long idpersona;
    @Column(name = "nro_documento")
    private String nroDocumento;
    private String complemento;
    private String nombres;
    @Column(name = "primer_apellido")
    private String primerApellido;
    @Column(name = "segundo_apellido")
    private String segundoApellido;
    @Column(name = "tercer_apellido")
    private String tercerApellido;
    @Column(name = "correo_electronico")
    private String correoElectronico;
    private String foto;
    private String telefono;
    private Integer celular;
    private String direccion;
    @Column(name = "fecha_nacimiento")
    private LocalDate fechaNacimiento;
    @Column(name = "tipo_sangre")
    private String tipoSangre;
    private String extension;
    @Column(name = "id_tipo_documento")
    private Long idTipoDocumento;
    @Column(name = "id_genero")
    private Long idGenero;
    @Column(name = "nro_contrato")
    private String nroContrato;
    private String estado;
    private String genero;
    @Column(name = "tipo_documento")
    private String tipoDocumento;
    private Long id_file_personal;
    private Long iduo;
}
