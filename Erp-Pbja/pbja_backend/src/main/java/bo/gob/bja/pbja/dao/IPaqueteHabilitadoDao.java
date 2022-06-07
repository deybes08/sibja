package bo.gob.bja.pbja.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.pbja.entities.ControlSubsidio;
import bo.gob.bja.pbja.entities.Paquete;
import bo.gob.bja.pbja.entities.PaqueteHabilitado;

public interface IPaqueteHabilitadoDao extends JpaRepository<PaqueteHabilitado, Long>{
    
    public List<Paquete> findByPaquete(Paquete paquete);
    public List<ControlSubsidio> findByControlSubsidio(ControlSubsidio controlSubsidio);


}
