package bo.gob.bja.suppv22.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.suppv22.entities.Familia;

public interface IFamiliaDao extends JpaRepository<Familia, Long> {
    
}
