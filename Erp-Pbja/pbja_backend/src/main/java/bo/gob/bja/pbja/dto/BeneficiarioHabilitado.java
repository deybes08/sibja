package bo.gob.bja.pbja.dto;

import java.io.Serializable;

import lombok.Data;

@Data
public class BeneficiarioHabilitado implements Serializable {
    
    private Long nro_ticket;
    private String nro_celuda;
    private String complemento;
    private String extension;
    private String nombres;
    private String primer_apellido;
    private String segundo_apellido;
    private String fecha_nacimiento;
    private String fecha_control_medico;
    private Integer nro_paquete;
    private String ci_titular;
    private String fecha_nacimiento_titular;
    private String nombre_completo_titular;
}
