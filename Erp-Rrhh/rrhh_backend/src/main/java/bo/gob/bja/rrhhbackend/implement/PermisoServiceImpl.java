package bo.gob.bja.rrhhbackend.implement;

import java.util.List;
import java.time.LocalDate;
import java.time.LocalTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.rrhhbackend.dao.IPermisoDao;
import bo.gob.bja.rrhhbackend.entities.Permiso;
import bo.gob.bja.rrhhbackend.services.IPermisoService;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Service
public class PermisoServiceImpl implements IPermisoService{
    
    @Autowired
    private IPermisoDao permisoDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<Permiso> findAll(){
        return (List<Permiso>) permisoDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Permiso findById(Long id) {
        return permisoDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public Permiso save(Permiso permiso) {
        return permisoDao.save(permiso);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        permisoDao.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Permiso> findByUsuario(Long idusuario) {
        return permisoDao.findByUsuario(idusuario);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Permiso> findByEstado(String valorListaEstado, Long idusuario) {
        return permisoDao.findByEstado(valorListaEstado, idusuario);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Permiso> findFilePersonal(Long idusuario2) {
        return permisoDao.findFilePersonal(idusuario2);
    }

    @Override
    @Transactional(readOnly = true)
    public Integer consultaVerificarPermiso(Long idusuario, LocalDate fechaInicioPeriodo, LocalDate fechaTerminoPeriodo) {
        return permisoDao.consultaVerificarPermiso(idusuario, fechaInicioPeriodo, fechaTerminoPeriodo);
    }

    String estadoEliminado = "Eliminado";

    @Override
    @Transactional(readOnly = true)
    public Page<Permiso> findByFilePersonalEmpleadoIdpersonaAndEstadoJustificacionNotAndFechaInicioGreaterThanEqualAndFechaTerminoLessThanEqualAndHoraInicioGreaterThanEqualAndHoraTerminoLessThanEqual(Long idusuario, String estadoEliminado, LocalDate fechaInicio, LocalDate fechaTermino, LocalTime horaInicio, LocalTime horaTermino, Pageable pageable) {
        return permisoDao.findByFilePersonalEmpleadoIdpersonaAndEstadoJustificacionNotAndFechaInicioGreaterThanEqualAndFechaTerminoLessThanEqualAndHoraInicioGreaterThanEqualAndHoraTerminoLessThanEqual(idusuario, estadoEliminado, fechaInicio, fechaTermino, horaInicio, horaTermino, pageable);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Page<Permiso> findByFilePersonalEmpleadoIdpersonaAndEstadoJustificacionAndEstadoJustificacionNotAndFechaInicioGreaterThanEqualAndFechaTerminoLessThanEqualAndHoraInicioGreaterThanEqualAndHoraTerminoLessThanEqual(Long idusuario, String estado, String estadoEliminado, LocalDate fechaInicio, LocalDate fechaTermino, LocalTime horaInicio, LocalTime horaTermino, Pageable pageable) {
        return permisoDao.findByFilePersonalEmpleadoIdpersonaAndEstadoJustificacionAndEstadoJustificacionNotAndFechaInicioGreaterThanEqualAndFechaTerminoLessThanEqualAndHoraInicioGreaterThanEqualAndHoraTerminoLessThanEqual(idusuario, estado, estadoEliminado, fechaInicio, fechaTermino, horaInicio, horaTermino, pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Permiso> listaDePermisosPorUsuario(Pageable pageable, String estado, String inicio, String fin, Long idusuario) {
        return permisoDao.listaDePermisosPorUsuario(pageable, estado, inicio, fin, idusuario);
    }

    @Override
    public Page<Permiso> listarTodos(Pageable pageable, String valor, String estado, String inicio, String fin) {
        return permisoDao.listarTodos(pageable, valor, estado, inicio, fin);
    }
}