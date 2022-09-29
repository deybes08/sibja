package bo.gob.bja.rrhhbackend.implement;

import bo.gob.bja.rrhhbackend.dao.IJustificacionDao;
import bo.gob.bja.rrhhbackend.entities.Justificacion;
import bo.gob.bja.rrhhbackend.services.IJustificacionService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class JustificacionServiceImpl implements IJustificacionService {

    @Autowired
    private IJustificacionDao justificacionDao;

    @Override
    @Transactional(readOnly = true)
    public List<Justificacion> findAll() {
        return (List<Justificacion>) justificacionDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Justificacion findById(Long id) {
        return justificacionDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public Justificacion save(Justificacion institucion) {
        return justificacionDao.save(institucion);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        justificacionDao.deleteById(id);
    }
}
