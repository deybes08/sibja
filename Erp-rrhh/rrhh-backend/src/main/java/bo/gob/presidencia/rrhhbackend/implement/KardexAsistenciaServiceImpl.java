package bo.gob.presidencia.rrhhbackend.implement;

import bo.gob.presidencia.rrhhbackend.dao.IKardexAsistenciaDao;
import bo.gob.presidencia.rrhhbackend.entities.KardexAsistencia;
import bo.gob.presidencia.rrhhbackend.services.IKardexAsistenciaService;
import java.time.LocalDate;
import java.time.LocalTime;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class KardexAsistenciaServiceImpl implements IKardexAsistenciaService{
    
    @Autowired
    private IKardexAsistenciaDao kardexAsistenciaDao;

    @Override
    @Transactional(readOnly = true)
    public Page<KardexAsistencia> findByEmpleadoId(Long idpersona, Pageable pageable) {
        return kardexAsistenciaDao.findByEmpleadoIdpersona(idpersona, pageable);
    } 

    @Override
    @Transactional(readOnly = true)
    public Page<KardexAsistencia> findByEmpleadoIdpersonaAndFechaGreaterThanEqualAndFechaLessThanEqual
         (Long idpersona, LocalDate fechaInicio, LocalDate fechaFin, Pageable pageable) {
        return kardexAsistenciaDao.findByEmpleadoIdpersonaAndFechaGreaterThanEqualAndFechaLessThanEqual
        ( idpersona, fechaInicio, fechaFin, pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<KardexAsistencia> findByFechaGreaterThanEqualAndFechaLessThanEqual(LocalDate fechaInicio, LocalDate fechaFin, Pageable pageable) {
        return kardexAsistenciaDao.findByFechaGreaterThanEqualAndFechaLessThanEqual(fechaInicio, fechaFin, pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<KardexAsistencia> findByHoraGreaterThanEqualAndHoraLessThanEqual(LocalTime horaInicio, LocalTime horaFin, Pageable pageable) {
        return kardexAsistenciaDao.findByHoraGreaterThanEqualAndHoraLessThanEqual(horaInicio, horaFin, pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<KardexAsistencia> findByEmpleadoIdpersonaAndHoraGreaterThanEqualAndHoraLessThanEqual(Long idpersona, LocalTime horaInicio, LocalTime horaFin, Pageable pageable) {
        return kardexAsistenciaDao.findByEmpleadoIdpersonaAndHoraGreaterThanEqualAndHoraLessThanEqual(idpersona, horaInicio, horaFin, pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<KardexAsistencia> findByEmpleadoIdpersonaAndFechaGreaterThanEqualAndFechaLessThanEqualAndHoraGreaterThanEqualAndHoraLessThanEqual
        (Long idpersona, LocalDate fechaInicio, LocalDate fechaFin, LocalTime horaInicio, LocalTime horaFin, Pageable pageable) {
        return kardexAsistenciaDao.findByEmpleadoIdpersonaAndFechaGreaterThanEqualAndFechaLessThanEqualAndHoraGreaterThanEqualAndHoraLessThanEqual
        (idpersona, fechaInicio, fechaFin, horaInicio, horaFin, pageable);
    }

    @Override
    public Page<KardexAsistencia> findByEmpleadoCodigo(Integer codigo, Pageable pageable) {
        return kardexAsistenciaDao.findByEmpleadoCodigo(codigo, pageable);
    }

    @Override
    public Page<KardexAsistencia> findByEmpleadoCodigoAndFechaGreaterThanEqualAndFechaLessThanEqual
        (Integer codigo, LocalDate fechaInicio, LocalDate fechaFin, Pageable pageable) {
        return kardexAsistenciaDao.findByEmpleadoCodigoAndFechaGreaterThanEqualAndFechaLessThanEqual(codigo, fechaInicio, fechaFin, pageable);
    }

    @Override
    public Page<KardexAsistencia> findByEmpleadoCodigoAndHoraGreaterThanEqualAndHoraLessThanEqual
        (Integer Codigo, LocalTime horaInicio, LocalTime horaFin, Pageable pageable) {
        return kardexAsistenciaDao.findByEmpleadoCodigoAndHoraGreaterThanEqualAndHoraLessThanEqual(Codigo, horaInicio, horaFin, pageable);
    }

    @Override
    public Page<KardexAsistencia> findByEmpleadoCodigoAndFechaGreaterThanEqualAndFechaLessThanEqualAndHoraGreaterThanEqualAndHoraLessThanEqual
        (Integer codigo, LocalDate fechaInicio, LocalDate fechaFin, LocalTime horaInicio, LocalTime horaFin, Pageable pageable) {
        return kardexAsistenciaDao.findByEmpleadoCodigoAndFechaGreaterThanEqualAndFechaLessThanEqualAndHoraGreaterThanEqualAndHoraLessThanEqual
        (codigo, fechaInicio, fechaFin, horaInicio, horaFin, pageable);
    }
  }
