package bo.gob.bja.pbja.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.pbja.entities.TipoFamilia;

public interface ITipoFamiliaDao extends JpaRepository<TipoFamilia, Long> {
    
}
