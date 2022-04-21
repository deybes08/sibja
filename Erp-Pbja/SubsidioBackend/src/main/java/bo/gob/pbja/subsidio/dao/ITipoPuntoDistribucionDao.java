package bo.gob.pbja.subsidio.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.pbja.subsidio.entities.TipoPuntoDistribucion;

public interface ITipoPuntoDistribucionDao extends JpaRepository<TipoPuntoDistribucion, Long>{
    
}
