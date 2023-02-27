package bo.gob.bja.pbjaGerencial.entitiesSecondary;

import java.io.Serializable;
import java.time.LocalDate;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;

import lombok.Data;

@Data
@Entity
public class Persona implements Serializable{

	private static final long serialVersionUID = 1L;
	
	@Id
    @Column(name = "Id")
    private Long id;
    @Column(name = "NombreCompleto")
    private String nombreCompleto; 
    @Column(name = "DocumentoIdentidad")
    private String documentoIdentidad;
    @Column(name = "CuentaBancaria")
    private Long cuentaBancaria;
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
    private LocalDate fechaNacimiento;    
    @Column(name = "Celular")
    private Integer celular;
    @Column(name = "AbonoCuenta")
    private String abonoCuenta;
    @Column(name = "FechaBancarizacion")
    private LocalDate fechaBancarizacion;
    @Column(name = "DepartamentoBancarizacion")
    private String departamentoBancarizacion;
    @Column(name = "TipoCuenta")
    private String tipoCuenta;
    @Column(name = "Email")
    private String email;
    @Column(name = "CuentaBancariaUsuario")
    private String cuentaBancariaUsuario;
    @Column(name = "TitularPagoVigente")
    private Integer titularPagoVigente;
    @Column(name = "paraPodado")
    private Integer paraPodado;
    @Column(name = "Expedido")
    private String expedido;
    @Column(name = "Establecimiento")
    private String establecimiento;
    @Column(name = "Departamento")
    private String departamento;
    private String tipo;
}
