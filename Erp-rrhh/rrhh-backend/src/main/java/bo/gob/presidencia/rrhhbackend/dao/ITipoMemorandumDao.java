package bo.gob.presidencia.rrhhbackend.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.presidencia.rrhhbackend.entities.TipoMemorandum;

public interface ITipoMemorandumDao extends JpaRepository<TipoMemorandum, Long> {
    
}
