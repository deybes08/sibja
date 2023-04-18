package bo.gob.bja.rrhhbackend.dao;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.rrhhbackend.entities.Licencia;

public interface ILicenciaDao extends JpaRepository<Licencia, Long> {
    @Query(value = "SELECT distinct justificacion.*,licencia.* FROM rrhh.licencia, \n"+
    "rrhh.justificacion, \n"+
    "rrhh.file_personal, \n"+
    "nucleo.persona, \n"+
    "seguridad.usuario \n"+
    "WHERE \n"+
    "licencia.id_justificacion = justificacion.id_justificacion AND \n"+
    "justificacion.id_file_personal = file_personal.id_file_personal AND \n"+
    "file_personal.idpersona = persona.idpersona AND \n"+
    "persona.idpersona  = usuario.idpersona AND \n"+
    "usuario.idusuario=:idusuario", nativeQuery = true)
    List<Licencia> findByUsuario(Long idusuario);

    @Query(value = "SELECT distinct justificacion.*,licencia.* FROM rrhh.licencia, \n"+ 
    "rrhh.justificacion, \n"+
    "rrhh.file_personal, \n"+
    "nucleo.persona, \n"+
    "seguridad.usuario \n"+
    "WHERE \n"+
    "licencia.id_justificacion = justificacion.id_justificacion AND \n"+ 
    "justificacion.id_file_personal = file_personal.id_file_personal AND \n"+ 
    "file_personal.idpersona = persona.idpersona AND \n"+
    "persona.idpersona  = usuario.idpersona AND \n"+
    "usuario.idusuario=:idusuario AND \n"+
    "justificacion.estado_justificacion =:valorListaEstado", nativeQuery = true)
    List<Licencia> findByEstado(String valorListaEstado, Long idusuario);

    /*@Query(value = "SELECT \n"+
    "file_personal.*, justificacion.*, licencia.* \n"+
    "FROM  seguridad.usuario \n"+
    "INNER JOIN nucleo.persona ON usuario.idpersona = persona.idpersona \n"+
    "INNER JOIN rrhh.empleado ON persona.idpersona = empleado.idpersona \n"+
    "INNER JOIN rrhh.file_personal ON empleado.idpersona = file_personal.idpersona \n"+
    "LEFT JOIN rrhh.justificacion ON file_personal.id_file_personal = justificacion.id_file_personal \n"+
    "LEFT JOIN rrhh.licencia ON justificacion.id_justificacion = licencia.id_justificacion \n"+
    "WHERE \n"+
    "usuario.idusuario =:idusuario", nativeQuery = true)
    List<Licencia> findFilePersonal(Long idusuario);*/
    
    

    String estadoEliminado = "Eliminado";
    
    Page<Licencia> findByFilePersonalEmpleadoIdpersonaAndEstadoJustificacionNotAndFechaInicioGreaterThanEqualAndFechaTerminoLessThanEqualAndHoraInicioGreaterThanEqualAndHoraTerminoLessThanEqual(
    Long idusuario, String estadoEliminado, LocalDate fechaInicio, LocalDate fechaTermino, LocalTime horaInicio, LocalTime horaTermino, Pageable pageable);

    Page<Licencia> findByFilePersonalEmpleadoIdpersonaAndEstadoJustificacionAndEstadoJustificacionNotAndFechaInicioGreaterThanEqualAndFechaTerminoLessThanEqualAndHoraInicioGreaterThanEqualAndHoraTerminoLessThanEqual(
    Long idusuario, String estado, String estadoEliminado, LocalDate fechaInicio, LocalDate fechaTermino, LocalTime horaInicio, LocalTime horaTermino, Pageable pageable);
        
    Page<Licencia> findByFilePersonalEmpleadoIdpersonaAndEstadoJustificacionNot(
    Long idusuario, String estadoEliminado, Pageable pageable);
    
}
