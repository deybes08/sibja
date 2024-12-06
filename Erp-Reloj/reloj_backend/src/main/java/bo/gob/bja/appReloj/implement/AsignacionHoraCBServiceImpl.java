package bo.gob.bja.appReloj.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.appReloj.daoSecondary.IAsignacionHoraCBDao;
import bo.gob.bja.appReloj.entitiesSecondary.AsignacionHoraCB;
import bo.gob.bja.appReloj.services.IAsignacionHoraCBService;

@Service
public class AsignacionHoraCBServiceImpl implements IAsignacionHoraCBService{
    
    @Autowired
    private IAsignacionHoraCBDao asignacionHoraCBDao;

    @Override
    @Transactional(readOnly = true)
    public List<AsignacionHoraCB> findAll() {
        return (List<AsignacionHoraCB>) asignacionHoraCBDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public AsignacionHoraCB findById(Long id) {
        return asignacionHoraCBDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public AsignacionHoraCB save(AsignacionHoraCB asignacionHoraCB) {
        return asignacionHoraCBDao.save(asignacionHoraCB);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        asignacionHoraCBDao.deleteById(id);
    }

    @Override
    public List<AsignacionHoraCB> findAsignacionVigentesCB() {
        return asignacionHoraCBDao.findAsignacionVigentesCB();
    }
}
