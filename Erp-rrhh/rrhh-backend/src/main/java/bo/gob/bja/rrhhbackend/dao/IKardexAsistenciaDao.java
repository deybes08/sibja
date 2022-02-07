package bo.gob.presidencia.rrhhbackend.dao;

import bo.gob.presidencia.rrhhbackend.entities.KardexAsistencia;
import java.time.LocalDate;
import java.time.LocalTime;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;


public interface IKardexAsistenciaDao extends JpaRepository<KardexAsistencia, Long>{
    
    Page<KardexAsistencia> findByEmpleadoIdpersona(Long idpersona, Pageable pageable);
        
    Page<KardexAsistencia> findByEmpleadoIdpersonaAndFechaGreaterThanEqualAndFechaLessThanEqual
            (Long idpersona, LocalDate fechaInicio, LocalDate fechaFin,Pageable pageable);
        
    Page<KardexAsistencia> findByFechaGreaterThanEqualAndFechaLessThanEqual
            (LocalDate fechaInicio, LocalDate fechaFin, Pageable pageable);
    
    Page<KardexAsistencia> findByHoraGreaterThanEqualAndHoraLessThanEqual
            (LocalTime horaInicio, LocalTime horaFin, Pageable pageable);
            
    Page<KardexAsistencia> findByEmpleadoIdpersonaAndHoraGreaterThanEqualAndHoraLessThanEqual
            (Long idpersona, LocalTime horaInicio, LocalTime horaFin, Pageable pageable);
            
    Page<KardexAsistencia> findByEmpleadoIdpersonaAndFechaGreaterThanEqualAndFechaLessThanEqualAndHoraGreaterThanEqualAndHoraLessThanEqual
            (Long idpersona, LocalDate fechaInicio, LocalDate fechaFin, LocalTime horaInicio, LocalTime horaFin, Pageable pageable);
            
    Page<KardexAsistencia> findByEmpleadoCodigo(Integer codigo, Pageable pageable);
            
    Page<KardexAsistencia> findByEmpleadoCodigoAndFechaGreaterThanEqualAndFechaLessThanEqual
            (Integer codigo, LocalDate fechaInicio, LocalDate fechaFin,Pageable pageable);
            
    Page<KardexAsistencia> findByEmpleadoCodigoAndHoraGreaterThanEqualAndHoraLessThanEqual
            (Integer Codigo, LocalTime horaInicio, LocalTime horaFin, Pageable pageable);
            
    Page<KardexAsistencia> findByEmpleadoCodigoAndFechaGreaterThanEqualAndFechaLessThanEqualAndHoraGreaterThanEqualAndHoraLessThanEqual
            (Integer codigo, LocalDate fechaInicio, LocalDate fechaFin, LocalTime horaInicio, LocalTime horaFin, Pageable pageable);
 }
