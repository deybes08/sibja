package bo.gob.presidencia.rrhhbackend.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.presidencia.rrhhbackend.entities.TipoTolerancia;

public interface ITipoToleranciaDao extends JpaRepository<TipoTolerancia, Long> {
    
}
