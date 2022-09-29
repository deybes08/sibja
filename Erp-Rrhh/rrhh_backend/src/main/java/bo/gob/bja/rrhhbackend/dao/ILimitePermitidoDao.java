package bo.gob.bja.rrhhbackend.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.rrhhbackend.entities.LimitePermitido;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ILimitePermitidoDao extends JpaRepository<LimitePermitido, Long> {

    @Modifying
    @Query(value = "UPDATE rrhh.limite_permitido SET estado = false WHERE id_limite_permitido = :id", nativeQuery = true)
    void eliminacionLogica(Long id);

}
