package bo.gob.bja.rrhhbackend.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.rrhhbackend.entities.TipoDocumentoSegip;

public interface ITipoDocumentoSegipDao extends JpaRepository<TipoDocumentoSegip, Long> {
    
}
