package bo.gob.bja.suppv22.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.suppv22.entities.Subsidio;
import bo.gob.bja.suppv22.entities.SuspencionSubsidio;


public interface ISuspencionSubsidioDao extends JpaRepository<SuspencionSubsidio, Long>{
    
    SuspencionSubsidio findBySubsidio(Subsidio subsidio); 
}
