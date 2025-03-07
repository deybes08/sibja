package bo.gob.bja.appReloj.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.appReloj.daoSecondary.ICompensacionTODao;
import bo.gob.bja.appReloj.entitiesSecondary.CompensacionTO;
import bo.gob.bja.appReloj.services.ICompensacionTOService;

@Service
public class CompensacionTOServiceImpl implements ICompensacionTOService{
    
    @Autowired
    private ICompensacionTODao compensacionTODao;

    @Override
    @Transactional(readOnly = true)
    public List<CompensacionTO> findAll() {
        return (List<CompensacionTO>) compensacionTODao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public CompensacionTO findById(Long id) {
        return compensacionTODao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public CompensacionTO save(CompensacionTO compensacionTO) {
        return compensacionTODao.save(compensacionTO);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        compensacionTODao.deleteById(id);
    }

    @Override
    public List<CompensacionTO> detalleByIdCompensacion(Long id) {
        return compensacionTODao.detalleByIdCompensacion(id);
    }
}
