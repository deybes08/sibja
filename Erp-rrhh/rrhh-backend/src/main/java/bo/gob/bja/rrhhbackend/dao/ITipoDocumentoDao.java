package bo.gob.bja.rrhhbackend.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.rrhhbackend.entities.TipoDocumento;

public interface ITipoDocumentoDao extends JpaRepository<TipoDocumento, Long> {
    
}
