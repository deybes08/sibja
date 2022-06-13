package bo.gob.bja.pbja.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.pbja.entities.Gestante;

public interface IGestanteDao extends JpaRepository<Gestante, Long>{
    
}
