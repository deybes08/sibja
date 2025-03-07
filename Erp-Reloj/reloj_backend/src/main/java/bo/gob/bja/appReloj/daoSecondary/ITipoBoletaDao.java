package bo.gob.bja.appReloj.daoSecondary;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.appReloj.entitiesSecondary.TipoBoleta;

public interface ITipoBoletaDao extends JpaRepository<TipoBoleta, Long>{
    
    List<TipoBoleta> findByEstadoTrue();
}
