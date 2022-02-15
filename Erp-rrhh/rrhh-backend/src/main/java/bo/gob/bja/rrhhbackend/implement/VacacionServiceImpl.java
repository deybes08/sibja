package bo.gob.bja.rrhhbackend.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.rrhhbackend.dao.IVacacionDao;
import bo.gob.bja.rrhhbackend.entities.Vacacion;
import bo.gob.bja.rrhhbackend.services.IVacacionService;

@Service
public class VacacionServiceImpl implements IVacacionService{
    
    @Autowired
    private IVacacionDao vacacionDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<Vacacion> findAll(){
        return (List<Vacacion>) vacacionDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Vacacion findById(Long id) {
        return vacacionDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public Vacacion save(Vacacion vacacion) {
        return vacacionDao.save(vacacion);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        vacacionDao.deleteById(id);
    }
}
