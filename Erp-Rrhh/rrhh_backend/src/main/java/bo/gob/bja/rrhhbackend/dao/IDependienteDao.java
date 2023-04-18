package bo.gob.bja.rrhhbackend.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.rrhhbackend.entities.Dependiente;

public interface IDependienteDao extends JpaRepository<Dependiente, Long> {
    
}
