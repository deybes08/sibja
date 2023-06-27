package bo.gob.bja.servicios.implement;

import bo.gob.bja.servicios.dao.IPuntoDistribucionSedemDao;
import bo.gob.bja.servicios.entities.PuntoDistribucionSedem;
import bo.gob.bja.servicios.services.IPuntoDistribucionSedemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PuntoDistribucionSedemServiceImpl implements IPuntoDistribucionSedemService {

    @Autowired
    private IPuntoDistribucionSedemDao puntoDistribucionSedemDao;

    @Override
    public PuntoDistribucionSedem findById(Long id) {
        return puntoDistribucionSedemDao.findById(id).orElse(null);
    }
}
