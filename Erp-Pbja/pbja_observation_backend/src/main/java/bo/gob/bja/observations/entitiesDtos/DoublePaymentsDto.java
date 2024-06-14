package bo.gob.bja.observations.entitiesDtos;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;

import javax.persistence.Id;

import lombok.Data;

@Data
public class DoublePaymentsDto implements Serializable{
	
    private static final long serialVersionUID = 1L;

    @Id
    private Integer codigoTransferencia;  
    private Integer codigoUnico;          
    private String codigoDocumento;      
    private String fechaNacimiento;      
    private String nombreCompleto;       
    private String codigoBeneficiario;   
    private String codigoObservacion;    
    private String codigoControl;        
    private LocalDate fechaPago;            
    private LocalTime horaPago;             
    private Integer monto;                
    private String entidadFinanciera;    
    private Integer numeroTransaccion;    
    private String transaccion;          
    private String codben;               
    private String tipoValidacion;       
    private String f2Isallavi1;          
    private String f4Devoluciones;       
    private String f3Sibja;              
    private Integer idfamilia;            
    private String tipoValidacionInicial;
   	
   	       
   
   	
}
