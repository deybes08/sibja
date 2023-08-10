package bo.gob.bja.buzon.implement;

import bo.gob.bja.buzon.daoSecondary.IPersonaDao;
import bo.gob.bja.buzon.entitiesSecondary.Persona;
import bo.gob.bja.buzon.services.IPersonaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PersonaServiceImpl implements IPersonaService {

    @Autowired
    private IPersonaDao personaDao;

    @Override
    @Transactional(readOnly = true)
    public Page<Persona> findAllPersonasBja(Pageable pageable, String busqueda) {
        return personaDao.findAllPersonasBja(pageable, busqueda);
    }
}
