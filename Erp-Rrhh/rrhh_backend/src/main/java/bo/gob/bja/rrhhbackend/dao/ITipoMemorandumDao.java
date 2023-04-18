package bo.gob.bja.rrhhbackend.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.rrhhbackend.entities.TipoMemorandum;

public interface ITipoMemorandumDao extends JpaRepository<TipoMemorandum, Long> {

    @Query(value = "select * \n"
            + "from rrhh.tipo_memorandum tm \n"
            + "where tm.habilitar_para_medico = false", nativeQuery = true)
    List<TipoMemorandum> findTipoMemorandumByAdministrativos();

    List<TipoMemorandum> findByEstadoTrueAndGrupoAsignacionTrueAndHabilitarParaMedicoTrue();

    List<TipoMemorandum> findByEstadoTrueAndGrupoAsignacionFalseAndHabilitarParaMedicoTrue();

    List<TipoMemorandum> findByEstadoTrueAndGrupoAsignacionTrueAndHabilitarParaAdministrativoTrue();

    List<TipoMemorandum> findByEstadoTrueAndGrupoAsignacionFalseAndHabilitarParaAdministrativoTrue();
}
