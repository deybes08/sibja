package bo.gob.presidencia.rrhhbackend.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.presidencia.rrhhbackend.entities.Feriado;

public interface IFeriadoDao extends JpaRepository<Feriado, Long> {
    
}
