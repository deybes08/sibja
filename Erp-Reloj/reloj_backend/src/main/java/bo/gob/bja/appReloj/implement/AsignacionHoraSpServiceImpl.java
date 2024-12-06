package bo.gob.bja.appReloj.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.appReloj.daoSecondary.IAsignacionHoraSpDao;
import bo.gob.bja.appReloj.entitiesSecondary.AsignacionHoraSp;
import bo.gob.bja.appReloj.services.IAsignacionHoraSpService;

@Service
public class AsignacionHoraSpServiceImpl implements IAsignacionHoraSpService{
    

    @Autowired
    private IAsignacionHoraSpDao asignacionHoraSpDao;

    @Override
    @Transactional(readOnly = true)
    public List<AsignacionHoraSp> findAll() {
        return (List<AsignacionHoraSp>) asignacionHoraSpDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public AsignacionHoraSp findById(Long id) {
        return asignacionHoraSpDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public AsignacionHoraSp save(AsignacionHoraSp asignacionHoraSp) {
        return asignacionHoraSpDao.save(asignacionHoraSp);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        asignacionHoraSpDao.deleteById(id);
    }

    @Override
    public List<AsignacionHoraSp> findAsignacionVigentesSp() {
        return asignacionHoraSpDao.findAsignacionVigentesSp();
    }
}
