package bo.gob.bja.rrhhbackend.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.rrhhbackend.dao.IDependienteDao;
import bo.gob.bja.rrhhbackend.entities.Dependiente;
import bo.gob.bja.rrhhbackend.services.IDependienteService;

@Service
public class DependienteServiceImpl implements IDependienteService{
    
    @Autowired
    private IDependienteDao dependienteDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<Dependiente> findAll(){
        return (List<Dependiente>) dependienteDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Dependiente findById(Long id) {
        return dependienteDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public Dependiente save(Dependiente dependiente) {
        return dependienteDao.save(dependiente);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        dependienteDao.deleteById(id);
    }
}
