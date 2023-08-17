package bo.gob.bja.suppv.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.suppv.dao.IActivacionSubsidioDao;
import bo.gob.bja.suppv.entities.ActivacionSubsidio;
import bo.gob.bja.suppv.services.IActivacionSubsidioService;

@Service
public class ActivacionServiceImpl implements IActivacionSubsidioService{
    
    @Autowired
    private IActivacionSubsidioDao activacionSubsidioDao;

    @Override
    @Transactional(readOnly = true)
    public List<ActivacionSubsidio> findAll() {
        return (List<ActivacionSubsidio>) activacionSubsidioDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public ActivacionSubsidio findById(Long id) {
        return activacionSubsidioDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public ActivacionSubsidio save(ActivacionSubsidio activacionSubsidio) {
        return activacionSubsidioDao.save(activacionSubsidio);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        activacionSubsidioDao.deleteById(id);
    }

    @Override
    public Page<ActivacionSubsidio> findByDescripcion(String buscar, Long idGestion, Pageable pageable) {
        return activacionSubsidioDao.findByDescripcion(buscar, idGestion, pageable);
    }

    @Override
    public ActivacionSubsidio findByEstado(String estado) {
        return activacionSubsidioDao.findByEstado(estado);
    }
}
