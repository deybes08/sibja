package bo.gob.bja.suppv.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.suppv.entities.PaqueteHabiltiadoSuppvHistorico;

public interface IPaqueteHabiltiadoSuppvHistoricoDao extends JpaRepository<PaqueteHabiltiadoSuppvHistorico, Long> {

    @Query(value = "select * \n"
            + "from historico.paquete_habilitado ph \n"
            + "where ph.estado_registro and ph.id = :id", nativeQuery = true)
    List<PaqueteHabiltiadoSuppvHistorico> findPaquetesByPersonaPostgres(Long id);
}
