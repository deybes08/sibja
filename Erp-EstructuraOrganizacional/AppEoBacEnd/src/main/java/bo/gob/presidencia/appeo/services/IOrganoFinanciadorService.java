package bo.gob.presidencia.appeo.services;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import bo.gob.presidencia.appeo.entities.FuenteFinanciamiento;
import bo.gob.presidencia.appeo.entities.OrganoFinanciador;

public interface IOrganoFinanciadorService {
    
    public List<OrganoFinanciador> findByAll();
    
    public OrganoFinanciador findById(Long id);
    
    public OrganoFinanciador save(OrganoFinanciador organoFinanciador);

    public Page <OrganoFinanciador> findByFuenteFinanciamiento(FuenteFinanciamiento fuenteFinanciamiento, Pageable pageable);

    public List<OrganoFinanciador> findByFuenteFinanciamiento(FuenteFinanciamiento fuenteFinanciamiento);
}
