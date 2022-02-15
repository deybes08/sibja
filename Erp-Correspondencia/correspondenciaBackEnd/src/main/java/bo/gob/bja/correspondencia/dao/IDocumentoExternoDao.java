package bo.gob.bja.correspondencia.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.correspondencia.entities.DocumentoExterno;

public interface IDocumentoExternoDao extends JpaRepository<DocumentoExterno, Long>{
    
}
