package bo.gob.bja.suppv.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.suppv.entities.Subsidio;
import bo.gob.bja.suppv.entities.SuspencionSubsidio;


public interface ISuspencionSubsidioDao extends JpaRepository<SuspencionSubsidio, Long>{
    
    SuspencionSubsidio findBySubsidio(Subsidio subsidio); 
}
