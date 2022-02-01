package bo.gob.presidencia.rrhhbackend.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.presidencia.rrhhbackend.dao.IInstitucionDao;
import bo.gob.presidencia.rrhhbackend.entities.Institucion;
import bo.gob.presidencia.rrhhbackend.services.IInstitucionService;

@Service
public class InstitucionServiceImpl implements IInstitucionService {
    
    @Autowired
    private IInstitucionDao institucionDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<Institucion> findAll(){
        return (List<Institucion>) institucionDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Institucion findById(Long id) {
        return institucionDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public Institucion save(Institucion institucion) {
        return institucionDao.save(institucion);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        institucionDao.deleteById(id);
    }
}
