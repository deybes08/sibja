package bo.gob.bja.suppv.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.suppv.entities.PaqueteHabiltiadoSuppvHistorico;

public interface IPaqueteHabiltiadoSuppvHistoricoDao extends JpaRepository<PaqueteHabiltiadoSuppvHistorico, Long> {

        @Query(value = "select * \n"
                        + "from historico.paquete_habilitado ph \n"
                        + "where ph.estado_registro and ph.id = :id \n"
                        + "order by ph.fecha_entrega desc, mes_gestacion desc", nativeQuery = true)
        List<PaqueteHabiltiadoSuppvHistorico> findPaquetesByPersonaPostgres(Long id);

        @Query(value = "select ph.* \n"
                        + "from historico.paquete_habilitado ph \n"
                        + "inner join historico.persona p on p.id = ph.id \n"
                        + "where ph.usuario_creacion = :usuario \n"
                        + "order by id_paquete_habilitado desc \n"
                        + "limit 15", nativeQuery = true)
        List<PaqueteHabiltiadoSuppvHistorico> findPaquetesByUsuario(String usuario);
}
