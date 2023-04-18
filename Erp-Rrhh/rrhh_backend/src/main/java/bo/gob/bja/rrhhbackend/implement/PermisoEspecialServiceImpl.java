package bo.gob.bja.rrhhbackend.implement;

import bo.gob.bja.rrhhbackend.dao.IPermisoEspecialDao;
import bo.gob.bja.rrhhbackend.entities.PermisoEspecial;
import bo.gob.bja.rrhhbackend.services.IPermisoEspecialService;
import java.sql.Date;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PermisoEspecialServiceImpl implements IPermisoEspecialService {

    @Autowired
    private IPermisoEspecialDao permisoEspecialDao;

    @Override
    @Transactional(readOnly = true)
    public Page<PermisoEspecial> findAll(Integer mes, Long id, Pageable page) {
        return (Page<PermisoEspecial>) permisoEspecialDao.findAll(mes, id, page);
    }

    @Override
    @Transactional(readOnly = true)
    public PermisoEspecial findById(Long id) {
        return permisoEspecialDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public PermisoEspecial save(PermisoEspecial permisoEspecial) {
        return permisoEspecialDao.save(permisoEspecial);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        permisoEspecialDao.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<PermisoEspecial> findAtendidos(Long id) {
        return permisoEspecialDao.findAtendidos(id);
    }

    @Override
    public Page<PermisoEspecial> findByEstadoJustificacion(String estado, String inicio, String fin, Pageable page) {
        return permisoEspecialDao.findByEstadoJustificacion(estado, inicio, fin, page);
    }

}
