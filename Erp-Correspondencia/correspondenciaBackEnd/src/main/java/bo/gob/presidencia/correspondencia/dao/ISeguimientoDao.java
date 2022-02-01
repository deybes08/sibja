package bo.gob.presidencia.correspondencia.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.presidencia.correspondencia.entities.Seguimiento;

public interface ISeguimientoDao extends JpaRepository<Seguimiento, Long>{
    
}
