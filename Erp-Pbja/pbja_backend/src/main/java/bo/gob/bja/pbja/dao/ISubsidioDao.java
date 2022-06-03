package bo.gob.bja.pbja.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.pbja.entities.CorresponsabilidadMadre;
import bo.gob.bja.pbja.entities.Subsidio;

public interface ISubsidioDao extends JpaRepository<Subsidio, Long> {
    
    List<CorresponsabilidadMadre> findByCorresponsabilidadMadre(CorresponsabilidadMadre corresponsabilidadMadre); 

}
