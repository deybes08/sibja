package bo.gob.bja.bancarizacion.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.bancarizacion.entities.MotivoDesbancarizacion;

public interface IMotivoDesbancarizacionDao extends JpaRepository<MotivoDesbancarizacion, Long>{
    
}
