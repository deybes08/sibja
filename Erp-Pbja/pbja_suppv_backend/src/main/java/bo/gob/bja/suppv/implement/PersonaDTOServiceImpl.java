package bo.gob.bja.suppv.implement;

import bo.gob.bja.suppv.dao.IPersonaDTODao;
import bo.gob.bja.suppv.entities.PersonaDTO;
import bo.gob.bja.suppv.services.IPersonaDTOService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PersonaDTOServiceImpl implements IPersonaDTOService {

    @Autowired
    private IPersonaDTODao personaDTODao;

    @Override
    @Transactional(readOnly = true)
    public PersonaDTO getPersona(Long id) {
        return personaDTODao.getPersona(id);
    }

    @Override
    public PersonaDTO getTitularSubsidio(Long id) {
        return personaDTODao.getTitularSubsidio(id);
    }

}
