package bo.gob.bja.rrhhbackend.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.rrhhbackend.entities.TipoMemorandum;

public interface ITipoMemorandumDao extends JpaRepository<TipoMemorandum, Long> {
    
}
