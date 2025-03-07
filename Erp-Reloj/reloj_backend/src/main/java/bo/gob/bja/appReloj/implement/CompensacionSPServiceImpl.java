package bo.gob.bja.appReloj.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.appReloj.daoSecondary.ICompensacionSPDao;
import bo.gob.bja.appReloj.entitiesSecondary.CompensacionSP;
import bo.gob.bja.appReloj.services.ICompensacionSPService;

@Service
public class CompensacionSPServiceImpl implements ICompensacionSPService{
    
    @Autowired
    private ICompensacionSPDao compensacionSPDao;

    @Override
    @Transactional(readOnly = true)
    public List<CompensacionSP> findAll() {
        return (List<CompensacionSP>) compensacionSPDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public CompensacionSP findById(Long id) {
        return compensacionSPDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public CompensacionSP save(CompensacionSP compensacionSP) {
        return compensacionSPDao.save(compensacionSP);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        compensacionSPDao.deleteById(id);
    }

    @Override
    public List<CompensacionSP> detalleByIdCompensacion(Long id) {
        return compensacionSPDao.detalleByIdCompensacion(id);
    }
}
