package bo.gob.bja.pbja.entities;

import java.io.Serializable;
import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Data;

@Data
@Entity
@Table(name = "paquete_entregado_sedem", schema = "subsidio")
public class PaqueteEntregadoSedem implements Serializable{
    
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_paquete_entregado_sedem")
    private Long idPaqueteEntregadoSedem;

    @Column(name = "Nro_distribucion")
    private Long nroDistribucion;
    @Column(name = "documento_identidad_beneficiaria")
    private String documentoIdentidadBeneficiaria;
    private String beneficiaria;
    @Column(name = "codigo_paquete_habilitado")
    private Long codigoPaqueteHabilitado;
    @Column(name = "nro_formulario")
    private String nroFormulario;
    @Column(name = "mes_gestacion")
    private Integer mesGestacion;
    @Column(name = "fecha_entrega")
    private LocalDateTime fechaEntrega;
    @Column(name = "tipo_subsidio")
    private String tipoSubsidio;
    @Column(name = "entregado_brigada")
    private Boolean entregadoBrigada;
    @Column(name = "codigo_punto_distribucion")
    private String codigoPuntoDistribucion;
}
