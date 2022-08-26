package bo.gob.bja.pbja.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.pbja.entities.Subsidio;
import bo.gob.bja.pbja.entities.SuspencionSubsidio;


public interface ISuspencionSubsidioDao extends JpaRepository<SuspencionSubsidio, Long>{
    
    SuspencionSubsidio findBySubsidio(Subsidio subsidio); 
}
