package bo.gob.bja.suppv22.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.suppv22.entities.ControlSubsidio;
import bo.gob.bja.suppv22.entities.Subsidio;

public interface IControlSubsidioDao extends JpaRepository<ControlSubsidio, Long>{
    
    public List<Subsidio> findBySubsidio(Subsidio subsidio);
}
