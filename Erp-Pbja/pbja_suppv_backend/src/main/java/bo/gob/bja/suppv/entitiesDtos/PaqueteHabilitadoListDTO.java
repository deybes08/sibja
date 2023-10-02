package bo.gob.bja.suppv.entitiesDtos;

import bo.gob.bja.suppv.entities.AsignacionCentroSalud;
import bo.gob.bja.suppv.entities.ControlSubsidio;
import bo.gob.bja.suppv.entities.TipoArea;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.io.Serializable;
import java.time.LocalDate;
import javax.persistence.Column;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import lombok.Data;

@Data
public class PaqueteHabilitadoListDTO implements Serializable{
    
    @Column(name = "id_paquete_habilitado")
    private Long idPaqueteHabilitado;
    @Column(name = "numero_paquete")
    private Integer numeroPaquete;
    private String estado;
    @Column(name = "fecha_desde")
    private LocalDate fechaDesde;
    @Column(name = "fecha_hasta")
    private LocalDate fechaHasta;
    @Column(name = "mes_gestacion")
    private String mesGestacion;


    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_asignacion_centrosalud")
    private AsignacionCentroSalud asignacionCentroSalud;

    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idControlSubsidio")
    private ControlSubsidio controlSubsidio;
    @Column(name = "fecha_vigente")
    private LocalDate fechaVigente;

    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_parametrica")
    private TipoArea tipoArea;
        
    @Column(columnDefinition = "integer default 0",name = "id_centro_salud_externo")
    private Long idCentroSaludExterno;
    
    private String nombreCentroSaludExterno;
    
    private Boolean firmado;
}
