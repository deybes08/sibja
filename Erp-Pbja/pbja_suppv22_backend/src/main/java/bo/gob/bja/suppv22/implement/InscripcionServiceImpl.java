package bo.gob.bja.suppv22.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.suppv22.dao.IInscripcionDao;
import bo.gob.bja.suppv22.entities.Inscripcion;
import bo.gob.bja.suppv22.services.IInscripcionService;

@Service
public class InscripcionServiceImpl implements IInscripcionService{
    
    @Autowired
    private IInscripcionDao inscripcionDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<Inscripcion> findAll(){
        return (List<Inscripcion>) inscripcionDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Inscripcion findById(Long id) {
        return inscripcionDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public Inscripcion save(Inscripcion inscripcion) {
        return inscripcionDao.save(inscripcion);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        inscripcionDao.deleteById(id);
    }
}
