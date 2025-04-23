package bo.gob.bja.suppv.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.suppv.dao.IPersonaSuppvHistoricoDao;
import bo.gob.bja.suppv.entities.PersonaSuppvHistorico;
import bo.gob.bja.suppv.services.IPersonaSuppvHistoricoService;

@Service
public class PersonaSuppvHistoricoServiceImpl implements IPersonaSuppvHistoricoService{
    
    @Autowired
    private IPersonaSuppvHistoricoDao personaSuppvHistoricoDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<PersonaSuppvHistorico> findAll(){
        return (List<PersonaSuppvHistorico>) personaSuppvHistoricoDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public PersonaSuppvHistorico findById(Long id) {
        return personaSuppvHistoricoDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public PersonaSuppvHistorico save(PersonaSuppvHistorico personaSuppvHistorico) {
        return personaSuppvHistoricoDao.save(personaSuppvHistorico);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        personaSuppvHistoricoDao.deleteById(id);
    }

    @Override
    public List<PersonaSuppvHistorico> findPersonaPostgres(String documentoIdentidad) {
        return personaSuppvHistoricoDao.findPersonaPostgres(documentoIdentidad);
    }
}
