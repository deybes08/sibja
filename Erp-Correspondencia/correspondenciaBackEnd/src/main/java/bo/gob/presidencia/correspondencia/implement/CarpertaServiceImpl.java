package bo.gob.presidencia.correspondencia.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.presidencia.correspondencia.dao.ICarpetaDao;
import bo.gob.presidencia.correspondencia.entities.Carpeta;
import bo.gob.presidencia.correspondencia.services.ICarpetaService;

@Service
public class CarpertaServiceImpl implements ICarpetaService{
    
    @Autowired
    private ICarpetaDao carpetaDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<Carpeta> findAll(){
        return (List<Carpeta>) carpetaDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Carpeta findById(Long id) {
        return carpetaDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public Carpeta save(Carpeta carpeta) {
        return carpetaDao.save(carpeta);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        carpetaDao.deleteById(id);
    }
}
