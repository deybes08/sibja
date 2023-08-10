package bo.gob.bja.buzon.services;

import bo.gob.bja.buzon.entities.PuntoDistribucionSedem;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface IPuntoDistribucionSedemService {

    public Page<PuntoDistribucionSedem> findByMunicipioIdMunicipio(Long idMunicipio, Pageable pageable);
}
