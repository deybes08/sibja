package bo.gob.bja.servicios.entitiesDtos;

import java.io.Serializable;
import java.time.LocalDate;
import lombok.Data;

@Data
public class ActividadBeneficiariaDTO implements Serializable{
    
    private Long codigo_paquete_habilitado;
    private String nro_cedula;
    private String id_expedido;
    private String expedido;      
    private String nombres;
    private String apellido_paterno;
    private String apellido_materno;
    private String tercer_ap;
    private LocalDate fecha_nacimiento;
    private LocalDate fecha_control;
    private Integer mes_gestacion;
    private String nombre_medico;
    private String boleta_control;
    private String tipo_subsidio;
    
}
