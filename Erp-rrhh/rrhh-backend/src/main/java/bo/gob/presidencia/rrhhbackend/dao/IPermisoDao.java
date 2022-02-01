package bo.gob.presidencia.rrhhbackend.dao;
import org.springframework.data.jpa.repository.JpaRepository;
import bo.gob.presidencia.rrhhbackend.entities.Permiso;

import java.time.LocalDate;
import java.time.LocalTime;

import org.springframework.data.repository.CrudRepository;

import java.util.List;
import org.springframework.data.jpa.repository.Query;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import org.springframework.data.jpa.repository.JpaRepository;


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
}