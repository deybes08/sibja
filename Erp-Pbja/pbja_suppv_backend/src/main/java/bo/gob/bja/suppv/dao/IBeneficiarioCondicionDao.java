package bo.gob.bja.suppv.dao;

import bo.gob.bja.suppv.entities.BeneficiarioCondicion;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IBeneficiarioCondicionDao extends JpaRepository<BeneficiarioCondicion, Long>{
    
}
