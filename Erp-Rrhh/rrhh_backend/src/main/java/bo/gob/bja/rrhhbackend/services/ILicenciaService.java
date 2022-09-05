package bo.gob.bja.rrhhbackend.services;

import java.util.List;
import java.time.LocalDate;
import java.time.LocalTime;

import bo.gob.bja.rrhhbackend.entities.Licencia;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ILicenciaService {
    
    public List<Licencia> findAll();

    public Licencia findById(Long id);

    public Licencia save(Licencia licencia);

    public void delete(Long id);

    public List<Licencia> findByUsuario(Long idusuario);

    public List<Licencia> findByEstado(String valorListaEstado, Long idusuario);

    //public List<Licencia> findFilePersonal(Long idusuario2);
    String estadoEliminado = "Eliminado";

    public Page<Licencia> findByFilePersonalEmpleadoIdpersonaAndEstadoJustificacionNotAndFechaInicioGreaterThanEqualAndFechaTerminoLessThanEqualAndHoraInicioGreaterThanEqualAndHoraTerminoLessThanEqual(
        Long idusuario, String estadoEliminado, LocalDate fechaInicio, LocalDate fechaTermino, LocalTime horaInicio, LocalTime horaTermino, Pageable pageable);

    public Page<Licencia> findByFilePersonalEmpleadoIdpersonaAndEstadoJustificacionAndEstadoJustificacionNotAndFechaInicioGreaterThanEqualAndFechaTerminoLessThanEqualAndHoraInicioGreaterThanEqualAndHoraTerminoLessThanEqual(
        Long idusuario, String estado, String estadoEliminado, LocalDate fechaInicio, LocalDate fechaTermino, LocalTime horaInicio, LocalTime horaTermino, Pageable pageable);
    
    public Page<Licencia> findByFilePersonalEmpleadoIdpersonaAndEstadoJustificacionNot(Long idusuario, String estadoEliminado,Pageable pageable);
}
