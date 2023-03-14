package bo.gob.bja.suppv.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.suppv.entities.GrupoFamilia;

public interface IGrupoFamiliaDao extends JpaRepository<GrupoFamilia, Long> {
    
}
