package bo.gob.presidencia.rrhhbackend.dao;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.presidencia.rrhhbackend.entities.Oficina;
import bo.gob.presidencia.rrhhbackend.entities.Piso;

public interface IOficinaDao extends JpaRepository<Oficina, Long>{
    
    Page<Oficina> findByPisoAndEstadoTrue(Piso piso, Pageable pageable);

    List<Oficina> findByPisoAndEstadoTrue(Piso piso);
}
