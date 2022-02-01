package bo.gob.presidencia.rrhhbackend.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.presidencia.rrhhbackend.dao.IGestionDao;
import bo.gob.presidencia.rrhhbackend.entities.Gestion;
import bo.gob.presidencia.rrhhbackend.services.IGestionService;

@Service
public class GestionServiceImpl implements IGestionService{
    
    @Autowired
    private IGestionDao gestionDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<Gestion> findAll(){
        return (List<Gestion>) gestionDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Gestion findById(Long id) {
        return gestionDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public Gestion save(Gestion gestion) {
        return gestionDao.save(gestion);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        gestionDao.deleteById(id);
    }
}
