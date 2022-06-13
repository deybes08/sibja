package bo.gob.bja.pbja.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.pbja.dao.IGestanteDao;
import bo.gob.bja.pbja.entities.Gestante;
import bo.gob.bja.pbja.services.IGestanteService;

@Service
public class GestanteServiceImpl implements IGestanteService{
    
    @Autowired
    private IGestanteDao gestanteDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<Gestante> findAll(){
        return (List<Gestante>) gestanteDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Gestante findById(Long id) {
        return gestanteDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public Gestante save(Gestante gestante) {
        return gestanteDao.save(gestante);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        gestanteDao.deleteById(id);
    }
}
