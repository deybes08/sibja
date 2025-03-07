package bo.gob.bja.appReloj.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.appReloj.daoSecondary.ICompensacionDao;
import bo.gob.bja.appReloj.entitiesSecondary.Compensacion;
import bo.gob.bja.appReloj.services.ICompensacionService;

@Service
public class CompensacionServiceImpl implements ICompensacionService{
    
    @Autowired
    private ICompensacionDao compensacionDao;

    @Override
    @Transactional(readOnly = true)
    public List<Compensacion> findAll() {
        return (List<Compensacion>) compensacionDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Compensacion findById(Long id) {
        return compensacionDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public Compensacion save(Compensacion compensacion) {
        return compensacionDao.save(compensacion);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        compensacionDao.deleteById(id);
    }

    @Override
    public List<Compensacion> detalleByIdCompensacion(Long id) {
        return compensacionDao.detalleByIdCompensacion(id);
    }
}
