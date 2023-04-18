package bo.gob.bja.suppv.implement;

import bo.gob.bja.suppv.dao.IControlSubsidioDao;
import bo.gob.bja.suppv.entities.ControlSubsidio;
import bo.gob.bja.suppv.services.IControlSubsidioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ControlSubsidioServiceImpl implements IControlSubsidioService {

    @Autowired
    private IControlSubsidioDao controlSubsidioDao;

    @Override
    @Transactional
    public ControlSubsidio save(ControlSubsidio controlSubsidio) {
        return controlSubsidioDao.save(controlSubsidio);
    }

    @Override
    @Transactional(readOnly = true)
    public ControlSubsidio findById(Long id) {
        return controlSubsidioDao.findById(id).orElse(null);
    }

}
