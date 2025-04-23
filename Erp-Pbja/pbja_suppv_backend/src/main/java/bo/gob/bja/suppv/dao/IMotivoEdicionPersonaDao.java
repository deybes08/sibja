package bo.gob.bja.suppv.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.suppv.entities.MotivoEdicionPersona;

public interface IMotivoEdicionPersonaDao extends JpaRepository<MotivoEdicionPersona, Long> {
    
}
