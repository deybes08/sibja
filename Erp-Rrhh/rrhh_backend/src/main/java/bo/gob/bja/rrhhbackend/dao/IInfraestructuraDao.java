package bo.gob.bja.rrhhbackend.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.rrhhbackend.entities.Infraestructura;
import org.springframework.data.jpa.repository.Query;

public interface IInfraestructuraDao extends JpaRepository<Infraestructura, Long> {

    List<Infraestructura> findByEstadoTrue();

    @Query(value = "select * from rrhh.infraestructura where id_infraestructura <> 1 and id_departamento in (\n"
            + "	select d.id_departamento \n"
            + "	from seguridad.usuariodepartamento ud join nucleo.departamento d using(id_departamento)\n"
            + "	join seguridad.usuario u on ud.idusuario = u.idusuario \n"
            + "	where u.usuario = :usuario \n"
            + ")\n"
            + "order by descripcion ;", nativeQuery = true)
    List<Infraestructura> findAllMedicos(String usuario);
}
