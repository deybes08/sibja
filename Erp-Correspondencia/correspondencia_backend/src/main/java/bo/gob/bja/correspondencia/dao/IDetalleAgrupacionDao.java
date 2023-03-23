package bo.gob.bja.correspondencia.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.correspondencia.entities.DetalleAgrupacion;

public interface IDetalleAgrupacionDao extends JpaRepository<DetalleAgrupacion, Long>{
    
}
