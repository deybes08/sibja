package bo.gob.bja.suppv.implement;

import bo.gob.bja.suppv.dao.IActividadDao;
import bo.gob.bja.suppv.entities.Actividad;
import bo.gob.bja.suppv.services.IActividadService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ActividadServiceImpl implements IActividadService {

    @Autowired
    private IActividadDao actividadDao;

    @Override
    @Transactional(readOnly = true)
    public List<Actividad> findAll() {
        return (List<Actividad>) actividadDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Actividad findById(Long id) {
        return actividadDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public Actividad save(Actividad actividad) {
        return actividadDao.save(actividad);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        actividadDao.deleteById(id);
    }

    @Override
    public Page<Actividad> findAllActividadWithPagination(String mes, String departamento, Pageable pageable, Long gestion,
    String tipoActividad) {
        return actividadDao.findAllActividadWithPagination(mes, departamento, pageable, gestion, tipoActividad);
    }

}
