package bo.gob.bja.appReloj.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.appReloj.daoSecondary.ICompensacionCBDao;
import bo.gob.bja.appReloj.entitiesSecondary.CompensacionCB;
import bo.gob.bja.appReloj.services.ICompensacionCBService;

@Service
public class CompensacionCBServiceImpl implements ICompensacionCBService{
    
    @Autowired
    private ICompensacionCBDao compensacionCBDao;

    @Override
    @Transactional(readOnly = true)
    public List<CompensacionCB> findAll() {
        return (List<CompensacionCB>) compensacionCBDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public CompensacionCB findById(Long id) {
        return compensacionCBDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public CompensacionCB save(CompensacionCB compensacionCB) {
        return compensacionCBDao.save(compensacionCB);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        compensacionCBDao.deleteById(id);
    }

    @Override
    public List<CompensacionCB> detalleByIdCompensacion(Long id) {
        return compensacionCBDao.detalleByIdCompensacion(id);
    }
}
