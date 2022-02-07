package bo.gob.presidencia.appeo.dao;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.presidencia.appeo.entities.FuenteFinanciamiento;
import bo.gob.presidencia.appeo.entities.OrganoFinanciador;

public interface IOrganoFinanciadorDao extends JpaRepository<OrganoFinanciador, Long> {
    
    Page <OrganoFinanciador> findByFuenteFinanciamiento(FuenteFinanciamiento fuenteFinanciamiento, Pageable pageable);

    List<OrganoFinanciador> findByFuenteFinanciamiento(FuenteFinanciamiento fuenteFinanciamiento);
}
