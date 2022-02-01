package bo.gob.presidencia.appeo.implement;

import bo.gob.presidencia.appeo.dao.IOrganigramaDao;
import bo.gob.presidencia.appeo.entities.Organigrama;
import bo.gob.presidencia.appeo.services.IOrganigramaService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OrganigramaServiceImpl implements IOrganigramaService{
    
    @Autowired
    private IOrganigramaDao organigramaDao;

    @Override
    @Transactional(readOnly = true)
    public List<Organigrama> findByAll() {
        return (List<Organigrama>) organigramaDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Organigrama findById(Long id) {
        return organigramaDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public Organigrama save(Organigrama organigrama) {
        return organigramaDao.save(organigrama);
    }    

    @Override
    @Transactional(readOnly = true)
    public Page<Organigrama> findByEstadoRegistro(boolean b,Pageable pageable) {
        return organigramaDao.findByEstadoRegistro(true, pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Organigrama> findByEstadoRegistro(boolean estadoRegistro) {
        return organigramaDao.findByEstadoRegistro(estadoRegistro);
    }

    @Override
    @Transactional(readOnly = false)
    public Integer clonarOrganigrama(Integer idorganigrama) {
        return organigramaDao.clonarOrganigrama(idorganigrama);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Organigrama> findOrganigrama(String descripcion, Pageable pageable) {
        return organigramaDao.findOrganigrama(descripcion, pageable);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Organigrama findByEstado(String estado) {
        return organigramaDao.findByEstado(estado);
    }
}
