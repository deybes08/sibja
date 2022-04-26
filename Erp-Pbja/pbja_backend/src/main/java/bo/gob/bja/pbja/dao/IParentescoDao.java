package bo.gob.bja.pbja.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.pbja.entities.Parentesco;

public interface IParentescoDao extends JpaRepository<Parentesco, Long> {
    
}
