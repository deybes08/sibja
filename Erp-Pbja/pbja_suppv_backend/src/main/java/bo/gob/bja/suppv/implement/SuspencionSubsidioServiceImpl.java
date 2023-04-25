package bo.gob.bja.suppv.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import bo.gob.bja.suppv.dao.ISuspencionSubsidioDao;
import bo.gob.bja.suppv.entities.SuspencionSubsidio;
import bo.gob.bja.suppv.services.ISuspencionSubsidioService;

@Service
public class SuspencionSubsidioServiceImpl implements ISuspencionSubsidioService {

    @Autowired
    private ISuspencionSubsidioDao suspencionSubsidioDao;

    @Override
    public List<SuspencionSubsidio> findAll() {
        return suspencionSubsidioDao.findAll();
    }

    @Override
    public SuspencionSubsidio findById(Long id) {
        return suspencionSubsidioDao.findById(id).orElse(null);
    }

    @Override
    public SuspencionSubsidio save(SuspencionSubsidio suspencionSubsidio) {
        return suspencionSubsidioDao.save(suspencionSubsidio);
    }
}
