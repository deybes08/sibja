package bo.gob.presidencia.rrhhbackend.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.presidencia.rrhhbackend.entities.LimitePermitido;

public interface ILimitePermitidoDao extends JpaRepository<LimitePermitido, Long> {
    
}
