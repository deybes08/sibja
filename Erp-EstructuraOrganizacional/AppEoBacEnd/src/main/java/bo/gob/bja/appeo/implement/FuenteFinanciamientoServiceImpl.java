package bo.gob.presidencia.appeo.implement;

import bo.gob.presidencia.appeo.dao.IFuenteFinanciamientoDao;
import bo.gob.presidencia.appeo.services.IFuenteFinanciamientoService;
import java.util.List;
import bo.gob.presidencia.appeo.entities.FuenteFinanciamiento;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class FuenteFinanciamientoServiceImpl implements IFuenteFinanciamientoService{
    
    @Autowired
    private IFuenteFinanciamientoDao fuenteFinanciamientoDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<FuenteFinanciamiento> findAll(){
        return (List<FuenteFinanciamiento>) fuenteFinanciamientoDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public FuenteFinanciamiento findById(Long id) {
        return fuenteFinanciamientoDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public FuenteFinanciamiento save(FuenteFinanciamiento fuenteFinanciamiento) {
        return fuenteFinanciamientoDao.save(fuenteFinanciamiento);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        fuenteFinanciamientoDao.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<FuenteFinanciamiento> findFuenteFinanciamiento(String descripcion, Pageable pageable) {
        return fuenteFinanciamientoDao.findFuenteFinanciamiento(descripcion, pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public List<FuenteFinanciamiento> findByEstadoRegistroTrue(){
        return (List<FuenteFinanciamiento>) fuenteFinanciamientoDao.findByEstadoRegistroTrue();
    }

    @Override
    @Transactional(readOnly = true)
    public List<FuenteFinanciamiento> findByEstado(){
        return (List<FuenteFinanciamiento>) fuenteFinanciamientoDao.findByEstado("VIGENTE");
    }
}
