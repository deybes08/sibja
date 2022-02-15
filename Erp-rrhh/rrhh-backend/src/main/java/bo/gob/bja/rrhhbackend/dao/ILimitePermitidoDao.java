package bo.gob.bja.rrhhbackend.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.rrhhbackend.entities.LimitePermitido;

public interface ILimitePermitidoDao extends JpaRepository<LimitePermitido, Long> {
    
}
