package bo.gob.bja.pbja.dao;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.pbja.entities.AsignacionTitularSuppv;

public interface IAsignacionTitularSuppvDao extends JpaRepository<AsignacionTitularSuppv, Long>{
    
}
