package bo.gob.bja.rrhhbackend.dao;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.rrhhbackend.entities.DetalleRequisito;
import bo.gob.bja.rrhhbackend.entities.Gestion;

public interface IDetalleRequisitoDao extends JpaRepository<DetalleRequisito, Long>{
    
    Page<DetalleRequisito> findByGestion(Gestion gestion, Pageable page);

    List<DetalleRequisito> findByGestion(Gestion gestion);
}
