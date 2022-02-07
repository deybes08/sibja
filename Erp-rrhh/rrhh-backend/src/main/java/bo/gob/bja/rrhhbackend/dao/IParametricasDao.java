package bo.gob.bja.rrhhbackend.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.rrhhbackend.entities.Parametricas;

public interface IParametricasDao extends JpaRepository<Parametricas, Long> {
    
}
