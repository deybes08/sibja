package bo.gob.bja.suppv.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.suppv.entities.CronogramaGestacional;

public interface ICronogramaGestacionalDao extends JpaRepository<CronogramaGestacional, Long>{
    
}
