package bo.gob.bja.suppv.entitiesDtos;

import java.time.LocalDate;

import lombok.Data;

@Data
public class SintesisTitularesModificadosDTO {

    private Long Id;
    private String documentoIdentidad;
    private Long codigoUnico;
    private String nombres;
    private String primerApellido;
    private String segundoApellido;
    private String tercerApellido;
    private LocalDate fechaNacimiento;
    private Integer celular;
    private Long expedido;
    private String sexo;
    private Integer tipoDocumentoIdentidad;
    private String codigoMunicipio;
    private String usuario;
}
