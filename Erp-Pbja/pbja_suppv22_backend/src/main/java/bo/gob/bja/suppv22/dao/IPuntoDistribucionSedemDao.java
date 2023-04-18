package bo.gob.bja.suppv22.dao;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.suppv22.entities.PuntoDistribucionSedem;

public interface IPuntoDistribucionSedemDao extends JpaRepository<PuntoDistribucionSedem, Long>{
    
    Page<PuntoDistribucionSedem> findByMunicipioIdMunicipio(Long idMunicipio, Pageable pageable);

    PuntoDistribucionSedem findByCodigoPuntoDistribucion(String codigo);
}
