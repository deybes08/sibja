package bo.gob.bja.registrarSistema.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.registrarSistema.dao.ICentroSaludDao;
import bo.gob.bja.registrarSistema.entities.CentroSalud;
import bo.gob.bja.registrarSistema.services.ICentroSaludService;

@Service
public class CentroSaludServiceImpl implements ICentroSaludService{
    
    @Autowired
    private ICentroSaludDao centroSaludDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<CentroSalud> findAll(){
        return (List<CentroSalud>) centroSaludDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public CentroSalud findById(Long id) {
        return centroSaludDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public CentroSalud save(CentroSalud centroSalud) {
        return centroSaludDao.save(centroSalud);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        centroSaludDao.deleteById(id);
    }
}
