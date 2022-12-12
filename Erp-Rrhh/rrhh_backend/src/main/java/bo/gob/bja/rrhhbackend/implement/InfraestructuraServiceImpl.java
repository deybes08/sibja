package bo.gob.bja.rrhhbackend.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.rrhhbackend.dao.IInfraestructuraDao;
import bo.gob.bja.rrhhbackend.entities.Infraestructura;
import bo.gob.bja.rrhhbackend.services.IInfraestructuraService;

@Service
public class InfraestructuraServiceImpl implements IInfraestructuraService {

    @Autowired
    private IInfraestructuraDao infraestructuraDao;

    @Override
    @Transactional(readOnly = true)
    public List<Infraestructura> findAll() {
        return (List<Infraestructura>) infraestructuraDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Infraestructura findById(Long id) {
        return infraestructuraDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public Infraestructura save(Infraestructura infraestructura) {
        return infraestructuraDao.save(infraestructura);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        infraestructuraDao.deleteById(id);
    }

    @Override
    public List<Infraestructura> findByEstadoTrue() {
        return infraestructuraDao.findByEstadoTrue();
    }

    @Override
    public List<Infraestructura> findAllMedicos(String usuario) {
        return infraestructuraDao.findAllMedicos(usuario);
    }
}
