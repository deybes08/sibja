package bo.gob.bja.pbja.entities;

import javax.persistence.Column;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;

@Data
@Entity
@Table(name ="beneficiario", schema = "nucleo_bono")
@DiscriminatorValue("BENEFICIARIO")
public class Beneficiario extends Persona{

    @Column(name="codigo_beneficiario", length = 15)
    private String codigoBeneficiario;
    private Boolean defuncion;
    @Column(length = 15) 
    private String tipo;

    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_pais")
    private Pais pais;

    @Column(name = "tipo_migrado", nullable = false, length = 15)
    private String tipoMigrado;
    @Column(name = "id_beneficiario_migrado", nullable = false)
    private Long idBeneficiarioMigrado;
    @Column(name = "codigo_unico_migrado", nullable = false)
    private Long codigoUnicoMigrado;
}
