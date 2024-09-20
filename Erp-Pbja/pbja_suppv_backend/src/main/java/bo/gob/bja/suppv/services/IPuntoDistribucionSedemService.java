package bo.gob.bja.suppv.services;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import bo.gob.bja.suppv.entities.PuntoDistribucionSedem;

public interface IPuntoDistribucionSedemService {

    public List<PuntoDistribucionSedem> findAll();

    public PuntoDistribucionSedem findById(Long id);

    public PuntoDistribucionSedem save(PuntoDistribucionSedem puntoDistribucionSedem);

    public void delete(Long id);

    public Page<PuntoDistribucionSedem> findByMunicipioIdMunicipio(Long idMunicipio, Pageable pageable);

    public PuntoDistribucionSedem findByCodigoPuntoDistribucion(String codigo);

    public List<PuntoDistribucionSedem> findAllPuntoDistribucion(Long idDepartamento);

}
