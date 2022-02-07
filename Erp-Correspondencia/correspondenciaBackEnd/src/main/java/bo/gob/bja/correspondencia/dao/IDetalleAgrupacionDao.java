package bo.gob.presidencia.correspondencia.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.presidencia.correspondencia.entities.DetalleAgrupacion;

public interface IDetalleAgrupacionDao extends JpaRepository<DetalleAgrupacion, Long>{
    
}
