package bo.gob.bja.appReloj.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.appReloj.daoSecondary.IAsignacionHoraTODao;
import bo.gob.bja.appReloj.entitiesSecondary.AsignacionHoraTO;
import bo.gob.bja.appReloj.services.IAsignacionHoraTOService;

@Service
public class AsignacionHoraTOServiceImpl implements IAsignacionHoraTOService{
    
    @Autowired
    private IAsignacionHoraTODao asignacionHoraTODao;

    @Override
    @Transactional(readOnly = true)
    public List<AsignacionHoraTO> findAll() {
        return (List<AsignacionHoraTO>) asignacionHoraTODao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public AsignacionHoraTO findById(Long id) {
        return asignacionHoraTODao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public AsignacionHoraTO save(AsignacionHoraTO asignacionHoraTO) {
        return asignacionHoraTODao.save(asignacionHoraTO);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        asignacionHoraTODao.deleteById(id);
    }

    @Override
    public List<AsignacionHoraTO> findAsignacionVigentesTO() {
        return asignacionHoraTODao.findAsignacionVigentesTO();
    }
}
