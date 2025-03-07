package bo.gob.bja.appReloj.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.appReloj.daoSecondary.ICompensacionScPDao;
import bo.gob.bja.appReloj.entitiesSecondary.CompensacionScP;
import bo.gob.bja.appReloj.services.ICompensacionScPService;

@Service
public class CompensacionScPServiceImpl implements ICompensacionScPService{
    
    @Autowired
    private ICompensacionScPDao compensacionScPDao;

    @Override
    @Transactional(readOnly = true)
    public List<CompensacionScP> findAll() {
        return (List<CompensacionScP>) compensacionScPDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public CompensacionScP findById(Long id) {
        return compensacionScPDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public CompensacionScP save(CompensacionScP compensacionScP) {
        return compensacionScPDao.save(compensacionScP);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        compensacionScPDao.deleteById(id);
    }

    @Override
    public List<CompensacionScP> detalleByIdCompensacion(Long id) {
        return compensacionScPDao.detalleByIdCompensacion(id);
    }
}
