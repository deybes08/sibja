package bo.gob.presidencia.correspondencia.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.presidencia.correspondencia.dao.ISeguimientoDao;
import bo.gob.presidencia.correspondencia.entities.Seguimiento;
import bo.gob.presidencia.correspondencia.services.ISeguimientoService;

@Service
public class SeguimientoServiceImpl implements ISeguimientoService{
    
    @Autowired
    private ISeguimientoDao seguimientoDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<Seguimiento> findAll(){
        return (List<Seguimiento>) seguimientoDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Seguimiento findById(Long id) {
        return seguimientoDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public Seguimiento save(Seguimiento seguimiento) {
        return seguimientoDao.save(seguimiento);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        seguimientoDao.deleteById(id);
    }
}
