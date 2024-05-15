package bo.gob.bja.suppv.entities;

import java.util.Objects;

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
@Table(name = "beneficiario", schema = "nucleo_bono")
@DiscriminatorValue("BENEFICIARIO")
public class Beneficiario extends Persona {

    private Boolean defuncion;

    @JsonIgnoreProperties({ "hibernateLazyInitializer", "handler" })
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_pais")
    private Pais pais;
    private Boolean pioc;

    @Column(name = "tipo_migrado", nullable = false, length = 20)
    private String tipoMigrado;
    @Column(name = "id_beneficiario_migrado", nullable = false)
    private Long idBeneficiarioMigrado;
    @Column(name = "codigo_unico_migrado", nullable = false)
    private Long codigoUnicoMigrado;

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        Beneficiario beneficiario = (Beneficiario) obj;
        return defuncion == beneficiario.defuncion &&
                pioc == beneficiario.pioc &&
                Objects.equals(tipoMigrado, beneficiario.tipoMigrado) &&
                idBeneficiarioMigrado.equals(beneficiario.idBeneficiarioMigrado) &&
                codigoUnicoMigrado.equals(beneficiario.codigoUnicoMigrado);
    }

    @Override
    public int hashCode() {
        return Objects.hash(defuncion, pioc, tipoMigrado, idBeneficiarioMigrado, codigoUnicoMigrado);
    }
}
