package bo.gob.presidencia.rrhhbackend.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.presidencia.rrhhbackend.entities.TipoDocumento;

public interface ITipoDocumentoDao extends JpaRepository<TipoDocumento, Long> {
    
}
