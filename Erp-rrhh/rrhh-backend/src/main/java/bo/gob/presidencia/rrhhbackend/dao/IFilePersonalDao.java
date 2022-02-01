package bo.gob.presidencia.rrhhbackend.dao;

import java.util.List;
import java.time.LocalDate;
import java.time.LocalTime;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.presidencia.rrhhbackend.entities.Empleado;
import bo.gob.presidencia.rrhhbackend.entities.FilePersonal;

public interface IFilePersonalDao extends JpaRepository<FilePersonal, Long> {
    
    FilePersonal findByEmpleado(Empleado empleado);

    @Query(value = "SELECT file_personal.*, empleado.*, persona.*  \n"+
    "FROM  seguridad.usuario  \n"+
    "INNER JOIN nucleo.persona ON usuario.idpersona = persona.idpersona  \n"+
    "INNER JOIN rrhh.empleado ON persona.idpersona = empleado.idpersona  \n"+
    "INNER JOIN rrhh.file_personal ON empleado.idpersona = file_personal.idpersona  \n"+
    "LEFT JOIN rrhh.justificacion ON file_personal.id_file_personal = justificacion.id_file_personal  \n"+
    "LEFT JOIN rrhh.licencia ON justificacion.id_justificacion = licencia.id_justificacion  \n"+
    "WHERE  \n"+
    "usuario.idusuario=:idusuario", nativeQuery = true)
    List<FilePersonal> findFilePersonal(Long idusuario);
}
