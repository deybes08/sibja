package bo.gob.presidencia.appeo.implement;

import bo.gob.presidencia.appeo.dao.IOrganigramaDetalleDao;
import bo.gob.presidencia.appeo.entities.Organigrama;
import bo.gob.presidencia.appeo.entities.OrganigramaDetalle;
import bo.gob.presidencia.appeo.entities.UnidadOrganizacional;
import bo.gob.presidencia.appeo.services.IOrganigramaDetalleService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OrganigramaDetalleServiceImpl implements IOrganigramaDetalleService{
    
    @Autowired
    private IOrganigramaDetalleDao organigramaDetDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<OrganigramaDetalle> findByAll() {
        return (List<OrganigramaDetalle>) organigramaDetDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public OrganigramaDetalle findById(Long id) {
        return organigramaDetDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public OrganigramaDetalle save(OrganigramaDetalle organigramadet) {
        return organigramaDetDao.save(organigramadet);
    }

    @Override
    @Transactional(readOnly = true)
    public List<OrganigramaDetalle> findByEstadoRegistro() {
        return organigramaDetDao.findByEstadoRegistro(true);
    }

    @Override
    public Page<OrganigramaDetalle> findByOrganigramaAndUnidadorganizacional(Organigrama organigrama, UnidadOrganizacional unidadOrganizacional, Pageable pageable) {
        return organigramaDetDao.findByOrganigramaAndUnidadorganizacionalAndEstadoRegistroTrue(organigrama, unidadOrganizacional, pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<OrganigramaDetalle> findByOrganigrama(Organigrama organigrama, Pageable pageable) {
        return organigramaDetDao.findByOrganigramaAndEstadoRegistroTrue(organigrama, pageable);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<OrganigramaDetalle> findByUnidadorganizacionalAndEstadoRegistroTrue(UnidadOrganizacional unidadOrganizacional) {
        return organigramaDetDao.findByUnidadorganizacionalAndEstadoRegistroTrue(unidadOrganizacional);
    }

    @Override
    @Transactional(readOnly = true)
    public List<OrganigramaDetalle> findDetalleByUnidadOrganizacional(Long iduo) {
        return (List<OrganigramaDetalle>) organigramaDetDao.findDetalleByUnidadOrganizacional(iduo);
    }

    @Override
    public void actulaizarOrganigramaDetalle(String estado, Long idorganigrama) {
       organigramaDetDao.actulaizarOrganigramaDetalle(estado, idorganigrama);
    }
}
