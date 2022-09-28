package bo.gob.bja.buzon.entities;

import java.io.Serializable;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "beneficiario", schema = "buzon")
@Data
public class Beneficiario implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_beneficiario")
    private Long idBeneficiario;
    private Long id;
    @Column(name = "nombrecompleto")
    private String nombreCompleto;
    @Column(name = "documentoidentidad")
    private String documentoIdentidad;
    @Column(name = "primerapellido")
    private String primerApellido;
    @Column(name = "primernombre")
    private String primerNombre;
    @Column(name = "segundoapellido")
    private String segundoApellido;
    @Column(name = "segundonombre")
    private String segundoNombre;
    @Column(name = "tercerapellido")
    private String tercerApellido;
    @Column(name = "fechanacimiento")
    private Date fechaNacimiento;
    private String celular;
    @Column(name = "correoelectronico")
    private String correoElectronico;

}
