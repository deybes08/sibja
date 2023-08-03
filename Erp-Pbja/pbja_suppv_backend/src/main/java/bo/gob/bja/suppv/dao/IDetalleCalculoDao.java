package bo.gob.bja.suppv.dao;

import bo.gob.bja.suppv.entities.DetalleCalculo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IDetalleCalculoDao extends JpaRepository<DetalleCalculo, Long>{
    
}
