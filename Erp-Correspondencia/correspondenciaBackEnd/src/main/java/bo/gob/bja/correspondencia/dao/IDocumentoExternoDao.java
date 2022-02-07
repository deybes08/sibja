package bo.gob.presidencia.correspondencia.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.presidencia.correspondencia.entities.DocumentoExterno;

public interface IDocumentoExternoDao extends JpaRepository<DocumentoExterno, Long>{
    
}
