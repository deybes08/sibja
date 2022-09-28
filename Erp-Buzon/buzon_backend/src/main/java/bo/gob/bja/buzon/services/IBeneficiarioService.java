package bo.gob.bja.buzon.services;

import bo.gob.bja.buzon.entities.Beneficiario;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface IBeneficiarioService {

    public Page<Beneficiario> findAll(Pageable page);

    public Beneficiario findById(Long id);

    public Beneficiario save(Beneficiario entidadbancaria);

    public void delete(Long id);

    public Beneficiario findByDocumentoIdentidad(String documentoIdentidad);
}
