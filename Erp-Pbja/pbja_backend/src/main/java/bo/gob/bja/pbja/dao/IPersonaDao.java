package bo.gob.bja.pbja.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.pbja.entities.Persona;

public interface IPersonaDao extends JpaRepository<Persona, Long>{
    
}
