package bo.gob.bja.rrhhbackend.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.rrhhbackend.entities.DetalleRequisito;

public interface IDetalleRequisitoDao extends JpaRepository<DetalleRequisito, Long>{
    
}
