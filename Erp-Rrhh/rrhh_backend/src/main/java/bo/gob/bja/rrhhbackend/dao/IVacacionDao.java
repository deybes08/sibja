package bo.gob.bja.rrhhbackend.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.rrhhbackend.entities.Vacacion;

public interface IVacacionDao extends JpaRepository<Vacacion, Long> {
    
}
