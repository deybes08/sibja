package bo.gob.bja.rrhhbackend.services;

import java.util.List;
import java.time.LocalDate;
import java.time.LocalTime;

import bo.gob.bja.rrhhbackend.dto.PermisoHorasDTO;
import bo.gob.bja.rrhhbackend.entities.Permiso;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface IPermisoService {
    
    public List<Permiso> findAll();

    public Permiso findById(Long id);

    public Permiso save(Permiso permiso);

    public void delete(Long id);

    public List<Permiso> findByUsuario(Long idusuario);

    public List<Permiso> findByEstado(String valorListaEstado, Long idusuario);

    public List<Permiso> findFilePersonal(Long idusuario2);

    public Integer consultaVerificarPermiso(Long idusuario, LocalDate fechaInicioPeriodo, LocalDate fechaTerminoPeriodo);

    String estadoEliminado = "Eliminado";

    public Page<Permiso> findByFilePersonalEmpleadoIdpersonaAndEstadoJustificacionNotAndFechaInicioGreaterThanEqualAndFechaTerminoLessThanEqualAndHoraInicioGreaterThanEqualAndHoraTerminoLessThanEqual(
        Long idusuario, String estadoEliminado, LocalDate fechaInicio, LocalDate fechaTermino, LocalTime horaInicio, LocalTime horaTermino, Pageable pageable);
    
    public Page<Permiso> findByFilePersonalEmpleadoIdpersonaAndEstadoJustificacionAndEstadoJustificacionNotAndFechaInicioGreaterThanEqualAndFechaTerminoLessThanEqualAndHoraInicioGreaterThanEqualAndHoraTerminoLessThanEqual(
        Long idusuario, String estado, String estadoEliminado, LocalDate fechaInicio, LocalDate fechaTermino, LocalTime horaInicio, LocalTime horaTermino, Pageable pageable);

    public Page<Permiso> listaDePermisosPorUsuario(Pageable pageable, String estado, String inicio, String fin, Long idusuario);
    public Page<Permiso> listarTodos(Pageable pageable, String valor, String estado, String inicio, String fin);

    public List<PermisoHorasDTO> permisosAnterioresHoras(Long idFile, Long idLimite, Integer mes);
}