package bo.gob.bja.correspondencia.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.correspondencia.entities.Seguimiento;

public interface ISeguimientoDao extends JpaRepository<Seguimiento, Long>{
    
}
