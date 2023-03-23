package bo.gob.bja.suppv22.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.suppv22.dao.ISubsidioDao;
import bo.gob.bja.suppv22.entities.Subsidio;
import bo.gob.bja.suppv22.services.ISubsidioService;

@Service
public class SubsidioServiceImpl implements ISubsidioService{
    
    @Autowired
    private ISubsidioDao subsidioDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<Subsidio> findAll(){
        return (List<Subsidio>) subsidioDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Subsidio findById(Long id) {
        return subsidioDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public Subsidio save(Subsidio subsidio) {
        return subsidioDao.save(subsidio);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        subsidioDao.deleteById(id);
    }
}
