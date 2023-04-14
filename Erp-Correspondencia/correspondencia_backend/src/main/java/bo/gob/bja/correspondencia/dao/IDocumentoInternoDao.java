package bo.gob.bja.correspondencia.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.correspondencia.entities.DocumentoInterno;

public interface IDocumentoInternoDao extends JpaRepository<DocumentoInterno, Long>{
    
}
