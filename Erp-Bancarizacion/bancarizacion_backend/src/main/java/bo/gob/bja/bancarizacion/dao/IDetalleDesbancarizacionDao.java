package bo.gob.bja.bancarizacion.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.bancarizacion.entities.DetalleDesbancarizacion;

public interface IDetalleDesbancarizacionDao extends JpaRepository<DetalleDesbancarizacion, Long>{
    
}
