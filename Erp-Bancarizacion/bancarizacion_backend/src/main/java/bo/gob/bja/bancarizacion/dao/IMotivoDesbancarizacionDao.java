package bo.gob.bja.bancarizacion.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.bancarizacion.entities.MotivoDesbancarizacion;

public interface IMotivoDesbancarizacionDao extends JpaRepository<MotivoDesbancarizacion, Long> {

    @Query(value = "select * \n"
            + "from \n"
            + "	bancarizacion.motivo_desbancarizacion md \n"
            + "inner join rrhh.parametricas p on \n"
            + "	p.id_parametrica = md.id_parametrica \n"
            + "where \n"
            + "	p.descripcion like concat('%',:motivo,'%')", nativeQuery = true)
    List<MotivoDesbancarizacion> findMotivo(String motivo);

    List<MotivoDesbancarizacion> findByEstadoTrue();
}
