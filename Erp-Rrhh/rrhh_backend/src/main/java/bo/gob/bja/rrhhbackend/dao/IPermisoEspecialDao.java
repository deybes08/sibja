package bo.gob.bja.rrhhbackend.dao;

import bo.gob.bja.rrhhbackend.entities.PermisoEspecial;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface IPermisoEspecialDao extends JpaRepository<PermisoEspecial, Long> {

    @Query(value = "select p.*, j.* \n"
            + "from rrhh.permiso_especial p join rrhh.justificacion j using(id_justificacion)\n"
            + "join rrhh.file_personal fp using(id_file_personal) join nucleo.persona p2 using(idpersona) \n"
            + "join seguridad.usuario u using(idpersona)\n"
            + "where EXTRACT(month from j.fecha_inicio)= ?1 and u.idusuario = ?2 and p.aprobado_rrhh = false and p.aprobado_superior = false  and estado_registro ", nativeQuery = true)
    List<PermisoEspecial> findAll(Integer mes, Long idUsuario);
}
