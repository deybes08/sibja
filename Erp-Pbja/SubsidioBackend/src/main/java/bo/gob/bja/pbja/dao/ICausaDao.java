package bo.gob.bja.pbja.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.pbja.entities.Causa;

public interface ICausaDao extends JpaRepository<Causa, Long> {
    
}
