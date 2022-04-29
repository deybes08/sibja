package bo.gob.bja.pbja.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.pbja.entities.Familia;

public interface IFamiliaDao extends JpaRepository<Familia, Long> {
    
}
