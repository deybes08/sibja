package bo.gob.bja.bancarizacion.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.bancarizacion.entities.Seguimiento;

public interface ISeguimientoDao extends JpaRepository<Seguimiento, Long>{
    
}
