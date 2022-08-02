package bo.gob.bja.pbja.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.pbja.entities.BeneficiarioCondicion;

public interface IBeneficiarioCondicionDao extends JpaRepository<BeneficiarioCondicion, Long>{
    
}
