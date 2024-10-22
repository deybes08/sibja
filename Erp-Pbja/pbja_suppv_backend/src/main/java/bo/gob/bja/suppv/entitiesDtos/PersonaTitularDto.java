package bo.gob.bja.suppv.entitiesDtos;

import java.time.LocalDate;

import lombok.Data;

@Data
public class PersonaTitularDto {
    
    private Long id;
    private String documentoIdentidad;
    private Long codigoUnico;
    private String primerNombre;
    private String segundoNombre;
    private String tercerNombre;
    private String primerApellido;
    private String segundoApellido;
    private String tercerApellido;
    private LocalDate fechaNacimiento;
    private Integer celular;
    private String tipo;
    private Long expedido;
    private String sexo;
    private String tipoDocumentoIdentidad;
    private String estado;
    private String codigoMunicipio;
    private String titularPago;
    private String familia;
}
