package bo.gob.bja.suppv.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.suppv.entities.TipoDocumento;

public interface ITipoDocumentoDao extends JpaRepository<TipoDocumento, Long>{
    
}
