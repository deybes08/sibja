package bo.gob.presidencia.correspondencia.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.presidencia.correspondencia.entities.Archivado;

public interface IArchivadoDao extends JpaRepository<Archivado, Long>{
    
}
