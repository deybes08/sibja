package bo.gob.bja.pbja.entitiesSecondary;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Data;

@Data
@Entity
@Table(name ="Tutores", schema = "dbo")
public class PersonaBJA implements Serializable{
    
    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "Id")
    private Long id;
    @Column(name = "DocumentoIdentidad")
    private String documentoIdentidad;
    @Column(name = "CodigoUnico")
    private Long codigoUnico;    
    @Column(name = "PrimerNombre")
    private String primerNombre;    
    @Column(name = "SegundoNombre")
    private String segundoNombre;    
    @Column(name = "TercerNombre")
    private String tercerNombre;    
    @Column(name = "PrimerApellido")
    private String primerApellido;    
    @Column(name = "SegundoApellido")
    private String segundoApellido;   
    @Column(name = "TercerApellido")
    private String tercerApellido;
    @Column(name = "FechaNacimiento")
    private LocalDateTime fechaNacimiento;

    @Column(name = "Complemento")
    private String complemento;
    @Column(name = "TipoDocumentoIdentidad")
    private Integer tipoDocumentoIdentidad;
    @Column(name = "Expedido")
    private String expedido;
    @Column(name = "Defuncion")
    private boolean defuncion;
    @Column(name = "Email")
    private String email;
    @Column(name = "Celular")
    private String celular;
    @Column(name = "Sexo")
    private String sexo;
}
