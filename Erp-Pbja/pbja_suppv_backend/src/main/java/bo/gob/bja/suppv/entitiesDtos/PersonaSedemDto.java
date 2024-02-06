package bo.gob.bja.suppv.entitiesDtos;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class PersonaSedemDto {
    
    private String nombre;
    @JsonProperty("aPaterno")
    private String aPaterno;
    @JsonProperty("aMaterno")
    private String aMaterno;
    @JsonProperty("aCasada")
    private String aCasada;
    private String fechaNacimiento;
    private String cedula;
    private Integer idcExpedido;
    private Integer celular;
}
