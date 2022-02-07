package bo.gob.presidencia.rrhhbackend.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.presidencia.rrhhbackend.entities.TipoContrato;

public interface ITipoContratoDao extends JpaRepository<TipoContrato, Long> {
    
}
