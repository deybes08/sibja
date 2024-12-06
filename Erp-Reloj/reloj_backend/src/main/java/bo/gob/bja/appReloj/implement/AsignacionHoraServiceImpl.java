package bo.gob.bja.appReloj.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.appReloj.daoSecondary.IAsignacionHoraDao;
import bo.gob.bja.appReloj.entitiesSecondary.AsignacionHora;
import bo.gob.bja.appReloj.services.IAsignacionHoraService;

@Service
public class AsignacionHoraServiceImpl implements IAsignacionHoraService{
    
    @Autowired
    private IAsignacionHoraDao asignacionHoraDao;

    @Override
    @Transactional(readOnly = true)
    public List<AsignacionHora> findAll() {
        return (List<AsignacionHora>) asignacionHoraDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public AsignacionHora findById(Long id) {
        return asignacionHoraDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public AsignacionHora save(AsignacionHora asignacionHora) {
        return asignacionHoraDao.save(asignacionHora);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        asignacionHoraDao.deleteById(id);
    }

    @Override
    public List<AsignacionHora> findAsignacionVigentes() {
        return asignacionHoraDao.findAsignacionVigentes();
    }
}
