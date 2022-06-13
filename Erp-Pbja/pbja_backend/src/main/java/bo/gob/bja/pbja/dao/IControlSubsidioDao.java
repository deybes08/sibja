package bo.gob.bja.pbja.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.pbja.entities.ControlSubsidio;
import bo.gob.bja.pbja.entities.Subsidio;

public interface IControlSubsidioDao extends JpaRepository<ControlSubsidio, Long>{
    
    public List<Subsidio> findBySubsidio(Subsidio subsidio);
}
