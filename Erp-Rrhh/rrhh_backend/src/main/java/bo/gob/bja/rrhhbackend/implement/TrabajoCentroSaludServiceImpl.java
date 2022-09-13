package bo.gob.bja.rrhhbackend.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.rrhhbackend.dao.ITrabajoCentroSaludDao;
import bo.gob.bja.rrhhbackend.entities.TrabajoCentroSalud;
import bo.gob.bja.rrhhbackend.services.ITrabajoCentroSaludService;

@Service
public class TrabajoCentroSaludServiceImpl implements ITrabajoCentroSaludService{
    
    @Autowired
    private ITrabajoCentroSaludDao trabajoCentroSaludDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<TrabajoCentroSalud> findAll(){
        return (List<TrabajoCentroSalud>) trabajoCentroSaludDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public TrabajoCentroSalud findById(Long id) {
        return trabajoCentroSaludDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public TrabajoCentroSalud save(TrabajoCentroSalud trabajoCentroSalud) {
        return trabajoCentroSaludDao.save(trabajoCentroSalud);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        trabajoCentroSaludDao.deleteById(id);
    }

    @Override
    public List<TrabajoCentroSalud> findCentroSaludAsignados(Long idAsignacionCentroSalud) {
        return trabajoCentroSaludDao.findCentroSaludAsignados(idAsignacionCentroSalud);
    }
}
