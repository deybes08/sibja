package bo.gob.bja.servicios.entitiesDtos;

import java.io.Serializable;

import lombok.Data;

@Data
public class PaqueteHabilitadosDTO implements Serializable {

    private Long codigo_paquete_habilitado;
    private String tipo_paquete;
    private String numero_formulario;
    private Integer mes_gestacion;
    private String fecha_control_medico;
    private String fecha_limite_del;
    private String fecha_limite_al;
    private String codigo_municipio;
    private String municipio;
    private String beneficiario_documento_identidad;
    private String beneficiario_complemento;
    private String beneficiario_expedido;
    private String beneficiario_nombres;
    private String beneficiario_primer_apellido;
    private String beneficiario_segundo_apellido;
    private String beneficiario_tercer_apellido;
    private String beneficiario_fecha_nacimiento;
    private String persona_autorizada_documento_identidad;
    private String persona_autorizada_fecha_nacimiento;
    private String persona_autorizada_nombre_completo;
    private String medico_nombre_completo;
    private Integer numero_paquete;
}
