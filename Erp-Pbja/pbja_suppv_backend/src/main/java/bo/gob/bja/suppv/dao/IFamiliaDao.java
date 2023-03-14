package bo.gob.bja.suppv.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.suppv.entities.Familia;

public interface IFamiliaDao extends JpaRepository<Familia, Long> {
    
}
