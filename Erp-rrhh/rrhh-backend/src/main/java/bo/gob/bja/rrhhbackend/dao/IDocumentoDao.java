package bo.gob.bja.rrhhbackend.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.rrhhbackend.entities.Documento;
import bo.gob.bja.rrhhbackend.entities.Requisito;

public interface IDocumentoDao extends JpaRepository<Documento, Long> {
    
    List<Documento> findByRequisito(Requisito requisito);
}
