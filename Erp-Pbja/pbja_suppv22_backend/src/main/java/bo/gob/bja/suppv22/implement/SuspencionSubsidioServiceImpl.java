package bo.gob.bja.suppv22.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import bo.gob.bja.suppv22.dao.ISuspencionSubsidioDao;
import bo.gob.bja.suppv22.entities.Subsidio;
import bo.gob.bja.suppv22.entities.SuspencionSubsidio;
import bo.gob.bja.suppv22.services.ISuspencionSubsidioService;

@Service
public class SuspencionSubsidioServiceImpl implements ISuspencionSubsidioService{
    
    @Autowired
    private ISuspencionSubsidioDao suspencionSubsidioDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<SuspencionSubsidio> findAll(){
        return (List<SuspencionSubsidio>) suspencionSubsidioDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public SuspencionSubsidio findById(Long id) {
        return suspencionSubsidioDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public SuspencionSubsidio save(SuspencionSubsidio suspencionSubsidio) {
        return suspencionSubsidioDao.save(suspencionSubsidio);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        suspencionSubsidioDao.deleteById(id);
    }

    @Override
    public SuspencionSubsidio findBySubsidio(Subsidio subsidio) {
        return suspencionSubsidioDao.findBySubsidio(subsidio);
    }
}
