package bo.gob.bja.appReloj.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.appReloj.daoSecondary.IAsignacionHoraScPDao;
import bo.gob.bja.appReloj.entitiesSecondary.AsignacionHoraScP;
import bo.gob.bja.appReloj.services.IAsignacionHoraScPService;

@Service
public class AsignacionHoraScPServiceImpl implements IAsignacionHoraScPService{
    
    @Autowired
    private IAsignacionHoraScPDao asignacionHoraScPDao;

    @Override
    @Transactional(readOnly = true)
    public List<AsignacionHoraScP> findAll() {
        return (List<AsignacionHoraScP>) asignacionHoraScPDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public AsignacionHoraScP findById(Long id) {
        return asignacionHoraScPDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public AsignacionHoraScP save(AsignacionHoraScP asignacionHoraScP) {
        return asignacionHoraScPDao.save(asignacionHoraScP);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        asignacionHoraScPDao.deleteById(id);
    }

    @Override
    public List<AsignacionHoraScP> findAsignacionVigentesScP() {
        return asignacionHoraScPDao.findAsignacionVigentesScP();
    }
}
