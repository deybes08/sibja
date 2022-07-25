package bo.gob.bja.pbja.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.pbja.entities.Beneficiario;

public interface IBeneficiarioDao extends JpaRepository<Beneficiario, Long>{
    
}
