package bo.gob.pbja.subsidio.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.pbja.subsidio.entities.Causa;

public interface ICausaDao extends JpaRepository<Causa, Long> {
    
}
