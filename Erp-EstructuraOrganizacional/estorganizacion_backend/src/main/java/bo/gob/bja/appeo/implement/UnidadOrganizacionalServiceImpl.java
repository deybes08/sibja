package bo.gob.bja.appeo.implement;

import bo.gob.bja.appeo.dao.IUnidadOrganizacionalDao;
import bo.gob.bja.appeo.entities.UnidadOrganizacional;
import bo.gob.bja.appeo.services.IUnidadOrganizacionalService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UnidadOrganizacionalServiceImpl implements IUnidadOrganizacionalService {

    @Autowired
    private IUnidadOrganizacionalDao uoDao;

    @Override
    @Transactional(readOnly = true)
    public List<UnidadOrganizacional> findByAll() {
        return (List<UnidadOrganizacional>) uoDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public UnidadOrganizacional findById(Long id) {
        return uoDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public UnidadOrganizacional save(UnidadOrganizacional uo) {
        return uoDao.save(uo);
    }

    @Override
    @Transactional(readOnly = true)
    public List<UnidadOrganizacional> findByEstadoRegistro() {
        return uoDao.findByEstadoRegistro(true);
    }

    @Override
    @Transactional(readOnly = true)
    public List<UnidadOrganizacional> findByDirecccionAdministrativa(Long idda) {
        return uoDao.findByDirecccionAdministrativa(idda);
    }

    @Override
    @Transactional
    public Page<UnidadOrganizacional> findUnidadOrganizacional(Long idda, String descripcion, Pageable pageable) {
        return uoDao.findUnidadOrganizacional(idda, descripcion, pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public List<UnidadOrganizacional> findByIdInfraestructura(Long id) {
        return uoDao.findByIdInfraestructura(id);
    }

    @Override
    public List<UnidadOrganizacional> infraestructuraPorUsuario(String usuario) {
        return uoDao.infraestructuraPorUsuario(usuario);
    }

    @Override
    public List<UnidadOrganizacional> infraestructuraPorUsuarioCompleto(String usuario) {
        return uoDao.infraestructuraPorUsuarioCompleto(usuario);
    }

    @Override
    public UnidadOrganizacional findByInfraestructura(Long idInfraestructura) {
        return uoDao.findByInfraestructura(idInfraestructura);
    }

    @Override
    public UnidadOrganizacional unidadOrganizacionalByMemorandum(Long idMemorandum) {
        return uoDao.unidadOrganizacionalByMemorandum(idMemorandum);
    }

}
