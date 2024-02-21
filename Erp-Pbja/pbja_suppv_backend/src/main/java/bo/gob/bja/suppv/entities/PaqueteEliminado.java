package bo.gob.bja.suppv.entities;

import java.io.Serializable;
import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.PrePersist;
import javax.persistence.Table;
import javax.servlet.http.HttpServletRequest;

import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import lombok.Data;

@Data
@Entity
@Table(name = "paquete_eliminado", schema = "subsidio")
public class PaqueteEliminado  implements Serializable{
	
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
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
    @Column(length = 25, name = "usuario_creacion")
    private String usuarioCreacion;
    @Column(name = "fecha_creacion")
    private LocalDateTime fechaCreacion;
    
    @PrePersist
    public void prePersist() {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.currentRequestAttributes())
                .getRequest();
        fechaCreacion = LocalDateTime.now();
        usuarioCreacion = request.getUserPrincipal().getName();
    }
}
