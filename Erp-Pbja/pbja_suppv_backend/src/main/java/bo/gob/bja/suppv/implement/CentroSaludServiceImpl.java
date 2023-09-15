package bo.gob.bja.suppv.implement;

import bo.gob.bja.suppv.dao.ICentroSaludDao;
import bo.gob.bja.suppv.entities.CentroSalud;
import bo.gob.bja.suppv.services.ICentroSaludService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CentroSaludServiceImpl implements ICentroSaludService {

    @Autowired
    private ICentroSaludDao centroSaludDao;

    @Override
    @Transactional(readOnly = true)
    public CentroSalud findById(Long id) {
        return centroSaludDao.findById(id).orElse(null);
    }

}
