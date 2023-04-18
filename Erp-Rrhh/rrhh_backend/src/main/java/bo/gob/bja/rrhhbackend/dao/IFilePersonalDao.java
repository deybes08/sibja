package bo.gob.bja.rrhhbackend.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.rrhhbackend.entities.Empleado;
import bo.gob.bja.rrhhbackend.entities.FilePersonal;

public interface IFilePersonalDao extends JpaRepository<FilePersonal, Long> {

    FilePersonal findByEmpleado(Empleado empleado);

    @Query(value = "SELECT file_personal.*, empleado.*, persona.*  \n"
            + "FROM  seguridad.usuario  \n"
            + "INNER JOIN nucleo.persona ON usuario.idpersona = persona.idpersona  \n"
            + "INNER JOIN rrhh.empleado ON persona.idpersona = empleado.idpersona  \n"
            + "INNER JOIN rrhh.file_personal ON empleado.idpersona = file_personal.idpersona  \n"
            + "LEFT JOIN rrhh.justificacion ON file_personal.id_file_personal = justificacion.id_file_personal  \n"
            + "LEFT JOIN rrhh.licencia ON justificacion.id_justificacion = licencia.id_justificacion  \n"
            + "WHERE  \n"
            + "usuario.idusuario=:idusuario", nativeQuery = true)
    List<FilePersonal> findFilePersonal(Long idusuario);

    @Query(value = "select fp.* \n"
            + "from seguridad.usuario u join nucleo.persona p using(idpersona) \n"
            + "join rrhh.empleado e using(idpersona) join rrhh.file_personal fp using(idpersona)\n"
            + "where idusuario =?1 limit 1", nativeQuery = true)
    FilePersonal findbyIdUsuario(Long idusuario);

    @Query(value = "select * from rrhh.file_personal\n" +
            "where idpersona = :idPersona", nativeQuery = true)
    FilePersonal findByIdPersona(Long idPersona);
}
