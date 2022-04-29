package bo.gob.bja.rrhhbackend.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.rrhhbackend.entities.Feriado;

public interface IFeriadoDao extends JpaRepository<Feriado, Long> {
    
}
