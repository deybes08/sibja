package bo.gob.bja.buzon.implement;

import bo.gob.bja.buzon.dao.IPuntoDistribucionSedemDao;
import bo.gob.bja.buzon.entities.PuntoDistribucionSedem;
import bo.gob.bja.buzon.services.IPuntoDistribucionSedemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class PuntoDistribucionSedemServiceImpl implements IPuntoDistribucionSedemService {

    @Autowired
    private IPuntoDistribucionSedemDao puntoDistribucionSedemDao;

    @Override
    public Page<PuntoDistribucionSedem> findByMunicipioIdMunicipio(Long idMunicipio, Pageable pageable) {
        return puntoDistribucionSedemDao.findByMunicipioIdMunicipio(idMunicipio, pageable);
    }
}
