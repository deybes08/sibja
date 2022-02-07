package bo.gob.presidencia.appeo.services;

import bo.gob.presidencia.appeo.entities.Organigrama;
import bo.gob.presidencia.appeo.entities.OrganigramaDetalle;
import bo.gob.presidencia.appeo.entities.UnidadOrganizacional;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface IOrganigramaDetalleService {
    
    public List<OrganigramaDetalle> findByAll();
    
    public OrganigramaDetalle findById(Long id);
    
    public OrganigramaDetalle save(OrganigramaDetalle organigramadet);
    
    public List<OrganigramaDetalle> findByEstadoRegistro();
    
    public Page<OrganigramaDetalle> findByOrganigrama(Organigrama organigrama, Pageable pageable);
    
    public Page<OrganigramaDetalle> findByOrganigramaAndUnidadorganizacional(Organigrama organigrama, UnidadOrganizacional unidadOrganizacional, Pageable pageable);
    
    public List<OrganigramaDetalle> findByUnidadorganizacionalAndEstadoRegistroTrue(UnidadOrganizacional unidadOrganizacional);

    public List<OrganigramaDetalle> findDetalleByUnidadOrganizacional(Long iduo);

    public void actulaizarOrganigramaDetalle(String estado, Long idorganigrama);
}
