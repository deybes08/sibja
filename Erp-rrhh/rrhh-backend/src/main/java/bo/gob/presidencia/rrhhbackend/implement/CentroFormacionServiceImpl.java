package bo.gob.presidencia.rrhhbackend.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.presidencia.rrhhbackend.dao.ICentroFormacionDao;
import bo.gob.presidencia.rrhhbackend.entities.CentroFormacion;
import bo.gob.presidencia.rrhhbackend.services.ICentroFormacionService;

@Service
public class CentroFormacionServiceImpl implements ICentroFormacionService{
    
    @Autowired
    private ICentroFormacionDao centroFormacionDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<CentroFormacion> findAll(){
        return (List<CentroFormacion>) centroFormacionDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public CentroFormacion findById(Long id) {
        return centroFormacionDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public CentroFormacion save(CentroFormacion centroFormacion) {
        return centroFormacionDao.save(centroFormacion);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        centroFormacionDao.deleteById(id);
    }
}
