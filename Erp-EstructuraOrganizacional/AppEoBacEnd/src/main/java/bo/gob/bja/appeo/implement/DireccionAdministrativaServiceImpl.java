package bo.gob.presidencia.appeo.implement;

import bo.gob.presidencia.appeo.dao.IDireccionAdministrativaDao;
import bo.gob.presidencia.appeo.entities.DireccionAdministrativa;
import bo.gob.presidencia.appeo.entities.Entidad;
import bo.gob.presidencia.appeo.services.IDireccionAdministrativaService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class DireccionAdministrativaServiceImpl implements IDireccionAdministrativaService{

    @Autowired
    private IDireccionAdministrativaDao daDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<DireccionAdministrativa> findByAll() {
        return (List<DireccionAdministrativa>) daDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public DireccionAdministrativa findById(Long id) {
        return daDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public DireccionAdministrativa save(DireccionAdministrativa da) {
        return daDao.save(da);
    }

    @Override
    @Transactional(readOnly = true)
    public List<DireccionAdministrativa> findByEstadoRegistro() {
        return daDao.findByEstadoRegistro(true);
    }

    @Override
    @Transactional(readOnly = true)
    public List<DireccionAdministrativa> findByEntidad(Entidad entidad) {
        return daDao.findByEntidadAndEstadoRegistroTrue(entidad);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<DireccionAdministrativa> findDireccionAdministrativa(String descripcion,Long identidad, Pageable pageable) {
        return daDao.findDireccionAdministrativa(descripcion,identidad, pageable);
    }
        
}
