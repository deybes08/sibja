package bo.gob.bja.pbja.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.pbja.entities.TipoPuntoDistribucion;

public interface ITipoPuntoDistribucionDao extends JpaRepository<TipoPuntoDistribucion, Long>{
    
}
