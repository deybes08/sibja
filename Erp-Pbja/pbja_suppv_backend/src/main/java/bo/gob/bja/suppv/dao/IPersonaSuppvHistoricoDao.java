package bo.gob.bja.suppv.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.suppv.entities.PersonaSuppvHistorico;

public interface IPersonaSuppvHistoricoDao extends JpaRepository<PersonaSuppvHistorico, Long> {

    @Query(value = "select * \n"
            + "from historico.persona p \n"
            + "where p.documentoidentidad = :documentoIdentidad \n"
            + "and p.estado_registro", nativeQuery = true)
    List<PersonaSuppvHistorico> findPersonaPostgres(String documentoIdentidad);
}
