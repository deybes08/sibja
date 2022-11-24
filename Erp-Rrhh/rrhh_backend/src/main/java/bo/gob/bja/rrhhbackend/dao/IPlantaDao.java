package bo.gob.bja.rrhhbackend.dao;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.rrhhbackend.entities.FilePersonal;
import bo.gob.bja.rrhhbackend.entities.Planta;

import java.util.List;

public interface IPlantaDao extends JpaRepository<Planta, Long>{
    
    Page<Planta> findByFilePersonalOrderByEstadoDesc(FilePersonal filePersonal, Pageable pageable);

    List<Planta> findByRutaRespladoIsNotNullAndFilePersonal(FilePersonal filePersonal);
}
