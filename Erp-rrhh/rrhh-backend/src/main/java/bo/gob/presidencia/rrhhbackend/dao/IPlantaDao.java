package bo.gob.presidencia.rrhhbackend.dao;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.presidencia.rrhhbackend.entities.FilePersonal;
import bo.gob.presidencia.rrhhbackend.entities.Planta;

public interface IPlantaDao extends JpaRepository<Planta, Long>{
    
    Page<Planta> findByFilePersonalOrderByEstadoDesc(FilePersonal filePersonal, Pageable pageable);
}
