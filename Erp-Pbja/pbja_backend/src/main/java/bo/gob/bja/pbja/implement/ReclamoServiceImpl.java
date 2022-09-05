package bo.gob.bja.pbja.implement;

import bo.gob.bja.pbja.dao.IReclamoDao;
import bo.gob.bja.pbja.entities.Reclamo;
import bo.gob.bja.pbja.services.IReclamoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ReclamoServiceImpl implements IReclamoService {

    @Autowired
    private IReclamoDao reclamoDao;

    @Override
    @Transactional(readOnly = true)
    public Page<Reclamo> findAll(Pageable pageable) {
        return (Page<Reclamo>) reclamoDao.findAll(pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public Reclamo findById(Long id) {
        return reclamoDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public Reclamo save(Reclamo reclamo) {
        return reclamoDao.save(reclamo);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        reclamoDao.deleteById(id);
    }

    @Override
    public Page<Reclamo> findByUsuario(int idUsuario, Pageable pageable) {
        return (Page<Reclamo>) reclamoDao.findByUsuario(idUsuario, pageable);
    }

}
