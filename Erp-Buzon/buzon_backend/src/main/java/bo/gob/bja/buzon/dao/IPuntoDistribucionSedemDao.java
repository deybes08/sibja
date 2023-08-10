package bo.gob.bja.buzon.dao;

import bo.gob.bja.buzon.entities.PuntoDistribucionSedem;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IPuntoDistribucionSedemDao extends JpaRepository<PuntoDistribucionSedem, Long> {

    Page<PuntoDistribucionSedem> findByMunicipioIdMunicipio(Long idMunicipio, Pageable pageable);
}
