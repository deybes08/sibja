package bo.gob.bja.suppv.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.suppv.entities.PuntoDistribucionHistorico;

public interface IPuntoDistribucionHistoricoDao extends JpaRepository<PuntoDistribucionHistorico, Long> {
    
}
