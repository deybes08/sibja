package bo.gob.bja.suppv.implement;

import bo.gob.bja.suppv.dao.ITitularDao;
import bo.gob.bja.suppv.entities.Titular;
import bo.gob.bja.suppv.services.ITitularService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TitularServiceImpl implements ITitularService {

    @Autowired
    private ITitularDao titularDao;

    @Override
    @Transactional
    public Titular save(Titular titular) {
        return titularDao.save(titular);
    }

    @Override
    public Titular findTitularAssigned(Long idPersona) {
        return titularDao.findTitularAssigned(idPersona);
    }
}
