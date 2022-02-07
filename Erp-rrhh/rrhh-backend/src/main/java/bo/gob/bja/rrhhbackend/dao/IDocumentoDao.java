package bo.gob.presidencia.rrhhbackend.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.presidencia.rrhhbackend.entities.Documento;
import bo.gob.presidencia.rrhhbackend.entities.Requisito;

public interface IDocumentoDao extends JpaRepository<Documento, Long> {
    
    List<Documento> findByRequisito(Requisito requisito);
}
