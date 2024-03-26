package bo.gob.bja.bancarizacion.dao;
import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.bancarizacion.entities.BeneficiarioSeguimiento;

public interface IBeneficiarioSeguimientoDao extends JpaRepository<BeneficiarioSeguimiento, Long> {
    
}
