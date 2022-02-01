package bo.gob.presidencia.rrhhbackend.services;

import bo.gob.presidencia.rrhhbackend.entities.KardexAsistencia;
import java.time.LocalDate;
import java.time.LocalTime;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface IKardexAsistenciaService {
    
    public Page<KardexAsistencia> findByEmpleadoId(Long idpersona, Pageable pageable);
    
    public Page<KardexAsistencia> findByEmpleadoIdpersonaAndFechaGreaterThanEqualAndFechaLessThanEqual
            (Long idpersona, LocalDate fechaInicio, LocalDate fechaFin, Pageable pageable);
    
    public Page<KardexAsistencia> findByFechaGreaterThanEqualAndFechaLessThanEqual
            (LocalDate fechaInicio, LocalDate fechaFin, Pageable pageable);
            
    public Page<KardexAsistencia> findByHoraGreaterThanEqualAndHoraLessThanEqual
            (LocalTime horaInicio, LocalTime horaFin, Pageable pageable);
            
    public Page<KardexAsistencia> findByEmpleadoIdpersonaAndHoraGreaterThanEqualAndHoraLessThanEqual
            (Long idpersona, LocalTime horaInicio, LocalTime horaFin, Pageable pageable);
            
    public Page<KardexAsistencia> findByEmpleadoIdpersonaAndFechaGreaterThanEqualAndFechaLessThanEqualAndHoraGreaterThanEqualAndHoraLessThanEqual
            (Long idpersona, LocalDate fechaInicio, LocalDate fechaFin, LocalTime horaInicio, LocalTime horaFin, Pageable pageable);
            
    public Page<KardexAsistencia> findByEmpleadoCodigo(Integer codigo, Pageable pageable);
    
    public Page<KardexAsistencia> findByEmpleadoCodigoAndFechaGreaterThanEqualAndFechaLessThanEqual
            (Integer codigo, LocalDate fechaInicio, LocalDate fechaFin,Pageable pageable);
            
    public Page<KardexAsistencia> findByEmpleadoCodigoAndHoraGreaterThanEqualAndHoraLessThanEqual
            (Integer Codigo, LocalTime horaInicio, LocalTime horaFin, Pageable pageable);
            
    public Page<KardexAsistencia> findByEmpleadoCodigoAndFechaGreaterThanEqualAndFechaLessThanEqualAndHoraGreaterThanEqualAndHoraLessThanEqual
            (Integer codigo, LocalDate fechaInicio, LocalDate fechaFin, LocalTime horaInicio, LocalTime horaFin, Pageable pageable);
}
