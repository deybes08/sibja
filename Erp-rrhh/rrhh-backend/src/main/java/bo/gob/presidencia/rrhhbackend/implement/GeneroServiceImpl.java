package bo.gob.presidencia.rrhhbackend.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.presidencia.rrhhbackend.dao.IGeneroDao;
import bo.gob.presidencia.rrhhbackend.entities.Genero;
import bo.gob.presidencia.rrhhbackend.services.IGeneroService;

@Service
public class GeneroServiceImpl implements IGeneroService{
    
    @Autowired
    private IGeneroDao generoDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<Genero> findAll(){
        return (List<Genero>) generoDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Genero findById(Long id) {
        return generoDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public Genero save(Genero genero) {
        return generoDao.save(genero);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        generoDao.deleteById(id);
    }
}
