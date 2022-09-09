package bo.gob.bja.rrhhbackend.implement;

import java.util.List;
import java.time.LocalDate;
import java.time.LocalTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.rrhhbackend.dao.ILicenciaDao;
import bo.gob.bja.rrhhbackend.entities.Licencia;
import bo.gob.bja.rrhhbackend.services.ILicenciaService;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Service
public class LicenciaServiceImpl implements ILicenciaService {

    @Autowired
    private ILicenciaDao licenciaDao;

    @Override
    @Transactional(readOnly = true)
    public List<Licencia> findAll() {
        return (List<Licencia>) licenciaDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Licencia findById(Long id) {
        return licenciaDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public Licencia save(Licencia licencia) {
        return licenciaDao.save(licencia);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        licenciaDao.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Licencia> findByUsuario(Long idusuario) {
        return licenciaDao.findByUsuario(idusuario);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Licencia> findByEstado(String valorListaEstado, Long idusuario) {
        return licenciaDao.findByEstado(valorListaEstado, idusuario);
    }

    /*@Override
    @Transactional(readOnly = true)
    public List<Licencia> findFilePersonal(Long idusuario2) {
        return licenciaDao.findFilePersonal(idusuario2);
    }*/

    @Override
    @Transactional(readOnly = true)
    public Page<Licencia> findByFilePersonalEmpleadoIdpersonaAndEstadoJustificacionNotAndFechaInicioGreaterThanEqualAndFechaTerminoLessThanEqualAndHoraInicioGreaterThanEqualAndHoraTerminoLessThanEqual(Long idusuario, String estadoEliminado, LocalDate fechaInicio, LocalDate fechaTermino, LocalTime horaInicio, LocalTime horaTermino, Pageable pageable) {
        return licenciaDao.findByFilePersonalEmpleadoIdpersonaAndEstadoJustificacionNotAndFechaInicioGreaterThanEqualAndFechaTerminoLessThanEqualAndHoraInicioGreaterThanEqualAndHoraTerminoLessThanEqual(idusuario, estadoEliminado, fechaInicio, fechaTermino, horaInicio, horaTermino, pageable);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Page<Licencia> findByFilePersonalEmpleadoIdpersonaAndEstadoJustificacionNot(Long idusuario, String estadoEliminado,Pageable pageable) {
        return licenciaDao.findByFilePersonalEmpleadoIdpersonaAndEstadoJustificacionNot(idusuario, estadoEliminado, pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Licencia> findByFilePersonalEmpleadoIdpersonaAndEstadoJustificacionAndEstadoJustificacionNotAndFechaInicioGreaterThanEqualAndFechaTerminoLessThanEqualAndHoraInicioGreaterThanEqualAndHoraTerminoLessThanEqual(Long idusuario, String estado, String estadoEliminado, LocalDate fechaInicio, LocalDate fechaTermino, LocalTime horaInicio, LocalTime horaTermino, Pageable pageable) {
        return licenciaDao.findByFilePersonalEmpleadoIdpersonaAndEstadoJustificacionAndEstadoJustificacionNotAndFechaInicioGreaterThanEqualAndFechaTerminoLessThanEqualAndHoraInicioGreaterThanEqualAndHoraTerminoLessThanEqual(idusuario, estado, estadoEliminado, fechaInicio, fechaTermino, horaInicio, horaTermino, pageable);
    }
}
