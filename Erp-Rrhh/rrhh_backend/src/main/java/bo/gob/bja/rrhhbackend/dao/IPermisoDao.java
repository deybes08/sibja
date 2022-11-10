package bo.gob.bja.rrhhbackend.dao;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.rrhhbackend.entities.Permiso;
import org.springframework.data.repository.query.Param;


public interface IPermisoDao extends JpaRepository<Permiso, Long> {
    /*@Query(value = "SELECT distinct justificacion.*,permiso.* FROM rrhh.permiso, \n"+ 
    "rrhh.justificacion, \n"+
    "rrhh.kardex_asistencia, \n"+
    "rrhh.file_personal, \n"+
    "nucleo.persona, \n"+
    "seguridad.usuario \n"+
    "WHERE \n"+
    "permiso.id_justificacion = justificacion.id_justificacion AND \n"+ 
    "justificacion.id_kardex_asistencia = kardex_asistencia.id_kardex_asistencia AND \n"+ 
    "kardex_asistencia.id_file_personal = file_personal.id_file_personal AND \n"+
    "file_personal.idpersona = persona.idpersona AND \n"+
    "persona.idpersona  = usuario.idpersona AND \n"+
    "usuario.idusuario=:idusuario", nativeQuery = true)
    List<Permiso> findByUsuario(Long idusuario);*/

    @Query(value = "SELECT distinct justificacion.*,permiso.* FROM rrhh.permiso, \n"+
    "rrhh.justificacion, \n"+
    "rrhh.file_personal, \n"+
    "nucleo.persona, \n"+
    "seguridad.usuario \n"+
    "WHERE \n"+
    "permiso.id_justificacion = justificacion.id_justificacion AND \n"+
    "justificacion.id_file_personal = file_personal.id_file_personal AND \n"+
    "file_personal.idpersona = persona.idpersona AND \n"+
    "persona.idpersona  = usuario.idpersona AND \n"+
    "usuario.idusuario=:idusuario", nativeQuery = true)
    List<Permiso> findByUsuario(Long idusuario);

    /*@Query(value = "SELECT distinct justificacion.*,permiso.* FROM rrhh.permiso, \n"+ 
    "rrhh.justificacion, \n"+
    "rrhh.kardex_asistencia, \n"+
    "rrhh.file_personal, \n"+
    "nucleo.persona, \n"+
    "seguridad.usuario \n"+
    "WHERE \n"+
    "permiso.id_justificacion = justificacion.id_justificacion AND \n"+ 
    "justificacion.id_kardex_asistencia = kardex_asistencia.id_kardex_asistencia AND \n"+ 
    "kardex_asistencia.id_file_personal = file_personal.id_file_personal AND \n"+
    "file_personal.idpersona = persona.idpersona AND \n"+
    "persona.idpersona  = usuario.idpersona AND \n"+
    "usuario.idusuario=:idusuario AND \n"+
    "justificacion.estado_justificacion =:valorListaEstado", nativeQuery = true)
    List<Permiso> findByEstado(String valorListaEstado, Long idusuario);*/

    @Query(value = "SELECT distinct justificacion.*,permiso.* FROM rrhh.permiso, \n"+ 
    "rrhh.justificacion, \n"+
    "rrhh.file_personal, \n"+
    "nucleo.persona, \n"+
    "seguridad.usuario \n"+
    "WHERE \n"+
    "permiso.id_justificacion = justificacion.id_justificacion AND \n"+ 
    "justificacion.id_file_personal = file_personal.id_file_personal AND \n"+ 
    "file_personal.idpersona = persona.idpersona AND \n"+
    "persona.idpersona  = usuario.idpersona AND \n"+
    "usuario.idusuario=:idusuario AND \n"+
    "justificacion.estado_justificacion =:valorListaEstado", nativeQuery = true)
    List<Permiso> findByEstado(String valorListaEstado, Long idusuario);

    @Query(value = "SELECT \n"+
    "file_personal.*, justificacion.*, permiso.* \n"+
    "FROM  seguridad.usuario \n"+
    "INNER JOIN nucleo.persona ON usuario.idpersona = persona.idpersona \n"+
    "INNER JOIN rrhh.empleado ON persona.idpersona = empleado.idpersona \n"+
    "INNER JOIN rrhh.file_personal ON empleado.idpersona = file_personal.idpersona \n"+
    "LEFT JOIN rrhh.justificacion ON file_personal.id_file_personal = justificacion.id_file_personal \n"+
    "LEFT JOIN rrhh.permiso ON justificacion.id_justificacion = permiso.id_justificacion \n"+
    "WHERE \n"+
    "usuario.idusuario =:idusuario", nativeQuery = true)
    List<Permiso> findFilePersonal(Long idusuario);

    @Query(value = "SELECT sum(TRUNC(EXTRACT(EPOCH FROM (permiso.hora_termino - permiso.hora_inicio))/60))  \n" +
    "FROM seguridad.usuario \n" +
    "INNER JOIN nucleo.persona ON usuario.idpersona = persona.idpersona \n" +
    "INNER JOIN rrhh.empleado ON persona.idpersona = empleado.idpersona \n" +
    "INNER JOIN rrhh.file_personal ON empleado.idpersona = file_personal.idpersona \n" + 
    "LEFT JOIN rrhh.justificacion ON file_personal.id_file_personal = justificacion.id_file_personal \n" + 
    "LEFT JOIN rrhh.permiso ON justificacion.id_justificacion = permiso.id_justificacion \n" +
    "WHERE  \n" +
    "usuario.idusuario =:idusuario AND \n" + 
    "(justificacion.estado_justificacion ='Solicitado' OR justificacion.estado_justificacion ='Autorizado' OR justificacion.estado_justificacion ='Aprobado') AND \n" + 
    "justificacion.fecha_inicio between :fechaInicioPeriodo and :fechaTerminoPeriodo AND \n" +
    "permiso.concepto = 'Personal'",nativeQuery = true)
    Integer consultaVerificarPermiso(Long idusuario, LocalDate fechaInicioPeriodo, LocalDate fechaTerminoPeriodo); 

    String estadoEliminado = "Eliminado";

    Page<Permiso> findByFilePersonalEmpleadoIdpersonaAndEstadoJustificacionNotAndFechaInicioGreaterThanEqualAndFechaTerminoLessThanEqualAndHoraInicioGreaterThanEqualAndHoraTerminoLessThanEqual(
    Long idusuario, String estadoEliminado, LocalDate fechaInicio, LocalDate fechaTermino, LocalTime horaInicio, LocalTime horaTermino, Pageable pageable);
    
    Page<Permiso> findByFilePersonalEmpleadoIdpersonaAndEstadoJustificacionAndEstadoJustificacionNotAndFechaInicioGreaterThanEqualAndFechaTerminoLessThanEqualAndHoraInicioGreaterThanEqualAndHoraTerminoLessThanEqual(
    Long idusuario, String estado, String estadoEliminado, LocalDate fechaInicio, LocalDate fechaTermino, LocalTime horaInicio, LocalTime horaTermino, Pageable pageable);

    @Query(value = "SELECT distinct justificacion.*," +
            "permiso.concepto, \n" +
            "permiso.hora_inicio, \n" +
            "permiso.hora_termino, \n" +
            "permiso.motivo, \n" +
            "permiso.id_limite_permitido\n" +
            "FROM rrhh.permiso,\n" +
            "     rrhh.justificacion,\n" +
            "     rrhh.file_personal,\n" +
            "     nucleo.persona,\n" +
            "     seguridad.usuario\n" +
            "WHERE UPPER(justificacion.estado_justificacion) like UPPER(replace(trim(:estado), '*', '%')||'%')\n" +
            "  AND (justificacion.fecha_solicitud BETWEEN date(:inicio) AND date(:fin))\n" +
            "  AND permiso.id_justificacion = justificacion.id_justificacion\n" +
            "  AND justificacion.id_file_personal = file_personal.id_file_personal\n" +
            "  AND file_personal.idpersona = persona.idpersona\n" +
            "  AND persona.idpersona = usuario.idpersona\n" +
            "  AND usuario.idusuario = :idusuario", nativeQuery = true)
    Page<Permiso> listaDePermisosPorUsuario(
            Pageable pageable,
            @Param("estado") String estado,
            @Param("inicio") String inicio,
            @Param("fin") String fin,
            @Param("idusuario") Long idusuario
    );

    @Query(value = "SELECT distinct persona.nro_documento,\n" +
            "                persona.nombres,\n" +
            "                persona.primer_apellido,\n" +
            "                persona.segundo_apellido,\n" +
            "                justificacion.*,\n" +
            "                permiso.concepto,\n" +
            "                permiso.hora_inicio,\n" +
            "                permiso.hora_termino,\n" +
            "                permiso.motivo,\n" +
            "                permiso.id_limite_permitido\n" +
            "FROM rrhh.permiso,\n" +
            "     rrhh.justificacion,\n" +
            "     rrhh.file_personal,\n" +
            "     nucleo.persona,\n" +
            "     seguridad.usuario\n" +
            "WHERE (UPPER(persona.nombres) ilike '%' || replace(:valor, ' ', '%') || '%' or\n" +
            "       UPPER(persona.primer_apellido) ilike '%' || replace(:valor, ' ', '%') || '%' or\n" +
            "       UPPER(persona.segundo_apellido) ilike '%' || replace(:valor, ' ', '%') || '%' or\n" +
            "       persona.nro_documento ilike '%' || replace(:valor, ' ', '%') || '%')\n" +
            "  AND UPPER(justificacion.estado_justificacion) like UPPER(replace(trim(:estado), '*', '%') || '%')\n" +
            "  AND (justificacion.fecha_solicitud BETWEEN date(:inicio) AND date(:fin))\n" +
            "  AND permiso.id_justificacion = justificacion.id_justificacion\n" +
            "  AND justificacion.id_file_personal = file_personal.id_file_personal\n" +
            "  AND file_personal.idpersona = persona.idpersona\n" +
            "  AND persona.idpersona = usuario.idpersona", nativeQuery = true)
    Page<Permiso> listarTodos(Pageable pageable, String valor, String estado, String inicio, String fin);

    @Query(value = "select j.fecha_solicitud,\n" +
            "       lp.cantidad_maxima,\n" +
            "       p.hora_inicio,\n" +
            "       p.hora_termino,\n" +
            "       tp.tipo_permiso,\n" +
            "       tp.id_limite_permitido\n" +
            "from rrhh.permiso p\n" +
            "         inner join rrhh.justificacion j on j.id_justificacion = p.id_justificacion\n" +
            "         inner join rrhh.limite_permitido lp on p.id_limite_permitido = lp.id_limite_permitido\n" +
            "         inner join rrhh.tipo_permiso tp on lp.id_limite_permitido = tp.id_limite_permitido\n" +
            "where id_file_personal = :idFile\n" +
            "  and lp.unidad_tiempo = 'HORAS'\n" +
            "  and tp.id_limite_permitido = :idLimite\n" +
            "  and (extract(month from j.fecha_inicio) = :mes);", nativeQuery = true)
    List<Object[]> permisosAnterioresHoras(Long idFile, Long idLimite, Integer mes);
}