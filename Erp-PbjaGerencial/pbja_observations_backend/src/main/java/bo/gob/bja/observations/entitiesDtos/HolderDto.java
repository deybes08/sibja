package bo.gob.bja.observations.entitiesDtos;

import java.io.Serializable;

import javax.persistence.Id;
import javax.persistence.PrePersist;

import lombok.Data;

@Data
public class HolderDto implements Serializable{

    private static final long serialVersionUID = 1L;

    @Id
    private Integer codigoUnico;       
    private Integer municipio;         
    private String primerApellido;    
    private String segundoApellido;   
    private String tercerApellido;    
    private String nombres;           
    private String tipoDocumento;     
    private String codigoDocumento;   
    private Integer extencionDocumento;
    private String fechaNacimiento;   
    private String sexo;              
    private Integer celular;           
    private String codigoObservacion; 
    private String mensaje;           
    private String transaccion;       
    private Integer campo00;           
    private Integer campo01;           
    private Integer campo02;           
    private String gestion;           
	
    @PrePersist
    public void prePersist() {
    }
}
