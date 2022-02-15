package bo.gob.bja.rrhhbackend.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import bo.gob.bja.rrhhbackend.entities.Infraestructura;
import bo.gob.bja.rrhhbackend.entities.Piso;

public interface IPisoDao extends JpaRepository<Piso, Long> {
    List<Piso> findByInfraestructura(Infraestructura infraestructura);   
    

}
