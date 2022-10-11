package bo.gob.bja.rrhhbackend.dao;

import bo.gob.bja.rrhhbackend.entities.PermisoEspecial;
import java.sql.Date;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface IPermisoEspecialDao extends JpaRepository<PermisoEspecial, Long> {

    @Query(value = "select p.*, j.* \n"
            + "from rrhh.permiso_especial p join rrhh.justificacion j using(id_justificacion)\n"
            + "join rrhh.file_personal fp using(id_file_personal) join nucleo.persona p2 using(idpersona) \n"
            + "join seguridad.usuario u using(idpersona)\n"
            + "where EXTRACT(month from j.fecha_inicio)= ?1 and u.idusuario = ?2 and j.estado_justificacion='PENDIENTE' and estado_registro ",
            countQuery = "select count(p.*) \n"
            + "from rrhh.permiso_especial p join rrhh.justificacion j using(id_justificacion)\n"
            + "join rrhh.file_personal fp using(id_file_personal) join nucleo.persona p2 using(idpersona) \n"
            + "join seguridad.usuario u using(idpersona)\n"
            + "where EXTRACT(month from j.fecha_inicio)= ?1 and u.idusuario = ?2 and j.estado_justificacion='PENDIENTE' and estado_registro ",
            nativeQuery = true)
    Page<PermisoEspecial> findAll(Integer mes, Long idUsuario, Pageable page);

    @Query(value = "select p.*, j.* \n"
            + "from rrhh.permiso_especial p join rrhh.justificacion j using(id_justificacion)\n"
            + "join rrhh.file_personal fp using(id_file_personal) join nucleo.persona p2 using(idpersona) \n"
            + "join seguridad.usuario u using(idpersona)\n"
            + "where j.estado_justificacion = 'AUTORIZADO' or j.estado_justificacion = 'NO AUTORIZADO' \n"
            + "and u.idusuario = ?1 and estado_registro ", nativeQuery = true)
    List<PermisoEspecial> findAtendidos(Long id);

    @Query(value = " select *\n"
            + "from rrhh.permiso_especial pe \n"
            + "join rrhh.justificacion j on pe.id_justificacion = j.id_justificacion \n"
            + "where pe.completado and j.estado_justificacion like :estado\n"
            + "and (j.fecha_inicio between TO_DATE(:inicio, 'yyyy-MM-dd') and TO_DATE(:fin, 'yyyy-MM-dd'))",
            countQuery = " select count(*)\n"
            + "from rrhh.permiso_especial pe \n"
            + "join rrhh.justificacion j on pe.id_justificacion = j.id_justificacion \n"
            + "where pe.completado and j.estado_justificacion like :estado\n"
            + "and (j.fecha_inicio between TO_DATE(:inicio, 'yyyy-MM-dd') and TO_DATE(:fin, 'yyyy-MM-dd'))",
            nativeQuery = true)
    Page<PermisoEspecial> findByEstadoJustificacion(String estado, String inicio, String fin, Pageable page);
}
