package bo.gob.bja.buzon.dao;

import bo.gob.bja.buzon.entities.Beneficiario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IBeneficiarioDao extends JpaRepository<Beneficiario, Long> {

    Beneficiario findByDocumentoIdentidad(String documentoIdentidad);
}
