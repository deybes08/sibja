package bo.gob.bja.pbja.entitiesSecondary;

import java.io.Serializable;
import java.time.LocalDate;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Data;

@Data
@Entity
@Table(name ="Madres", schema = "dbo")
public class GestanteSuppv implements Serializable{
    
    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "Id")
    private Long id;
    @Column(name = "DocumentoIdentidad")
    private String documentoIdentidad;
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
    private LocalDate fechaNacimiento;

    @Column(name = "Complemento")
    private String complemento;
    @Column(name = "Expedido")
    private String expedido;
    @Column(name = "Defuncion")
    private boolean defuncion;
    @Column(name = "Email")
    private String email;
    @Column(name = "Celular")
    private String celular;

    @Column(name = "IdCorresponsabilidadMadre")
    private Long idCorresponsabilidadMadre;
    @Column(name = "NumeroEmbarazo")
    private String numeroEmbarazo;
    @Column(name = "FechaInscripcion")
    private String fechaInscripcion;
    @Column(name = "FechaUltimaMenstruacion")
    private String fechaUltimaMenstruacion;
    @Column(name = "UltimoControl")
    private String ultimoControl;
    @Column(name = "FechaUltimoControl")
    private String fechaUltimoControl;

    @Column(name = "Tipo")
    private String tipo;  
}
