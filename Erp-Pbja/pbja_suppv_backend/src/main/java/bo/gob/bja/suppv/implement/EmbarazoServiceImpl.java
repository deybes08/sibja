package bo.gob.bja.suppv.implement;

import bo.gob.bja.suppv.dao.IEmbarazoDao;
import bo.gob.bja.suppv.entities.Embarazo;
import bo.gob.bja.suppv.services.IEmbarazoService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EmbarazoServiceImpl implements IEmbarazoService {

    @Autowired
    private IEmbarazoDao embarazoDao;

    @Override
    @Transactional(readOnly = true)
    public Embarazo findById(Long id) {
        return embarazoDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public Embarazo save(Embarazo embarazo) {
        return embarazoDao.save(embarazo);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Embarazo> findEmbarazoByIdPersona(Long idPersona) {
        return embarazoDao.findEmbarazoByIdPersona(idPersona);
    }

    @Override
    @Transactional(readOnly = true)
    public Embarazo findEmbarazoByIdSubsidio(Long id) {
        return embarazoDao.findEmbarazoByIdSubsidio(id);
    }

    @Override
    public List<Embarazo> verificarNroEmbarazo(Long idPersona, Integer nroEmbarazo) {
        return embarazoDao.verificarNroEmbarazo(idPersona, nroEmbarazo);
    }
}
