package bo.gob.presidencia.correspondencia.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.presidencia.correspondencia.entities.DocumentoInterno;

public interface IDocumentoInternoDao extends JpaRepository<DocumentoInterno, Long>{
    
}
