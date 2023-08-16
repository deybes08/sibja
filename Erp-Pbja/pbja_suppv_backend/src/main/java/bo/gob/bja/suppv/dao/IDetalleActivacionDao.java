package bo.gob.bja.suppv.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.suppv.entities.DetalleActivacion;

public interface IDetalleActivacionDao extends JpaRepository<DetalleActivacion, Long> {
    
}
