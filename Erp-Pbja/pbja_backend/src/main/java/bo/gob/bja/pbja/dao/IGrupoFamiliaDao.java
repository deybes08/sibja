package bo.gob.bja.pbja.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.pbja.entities.GrupoFamilia;

public interface IGrupoFamiliaDao extends JpaRepository<GrupoFamilia, Long> {
    
}
