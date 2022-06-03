package bo.gob.bja.pbja.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.pbja.dao.IControlSubsidioDao;
import bo.gob.bja.pbja.entities.ControlMadre;
import bo.gob.bja.pbja.entities.ControlSubsidio;
import bo.gob.bja.pbja.entities.Subsidio;
import bo.gob.bja.pbja.services.IControlSubsidioService;

@Service
public class ControlSubsidioServiceImpl implements IControlSubsidioService{
    
    @Autowired
    private IControlSubsidioDao controlSubsidioDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<ControlSubsidio> findAll(){
        return (List<ControlSubsidio>) controlSubsidioDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public ControlSubsidio findById(Long id) {
        return controlSubsidioDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public ControlSubsidio save(ControlSubsidio controlSubsidio) {
        return controlSubsidioDao.save(controlSubsidio);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        controlSubsidioDao.deleteById(id);
    }

    @Override
    public List<Subsidio> findBySubsidio(Subsidio subsidio) {
        return controlSubsidioDao.findBySubsidio(subsidio);
    }

    @Override
    public List<ControlMadre> findByControlMadre(ControlMadre controlMadre) {
        return controlSubsidioDao.findByControlMadre(controlMadre);
    }
    
}
