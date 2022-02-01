package bo.gob.presidencia.appReloj.services;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import bo.gob.presidencia.appReloj.entities.Marcados;

public interface IMarcadosService {
    
    public List<Marcados> findByAll();
    
    public Marcados findById(Long id);
/********************* */
    Page<Marcados> findByMarcadoresBiometricos(Pageable pageable);

    //Page<Marcados> findByMarcadorBiometricoCodigo(Integer codigo, Pageable pageable);
/********************* */
    Page<Marcados> findByMarcadorBiometrico(Long idmarcador, Pageable pageable);

    Page<Marcados> findByMarcadorBiometricoIdmarcadorAndCodigo(Long idmarcador, Integer codigo, Pageable pageable);

    public Page<Marcados> findByMarcadorBiometricoIdmarcadorAndFechaGreaterThanEqualAndFechaLessThanEqual(
        Long idmarcador,LocalDate fechaInicio, LocalDate fechaFin,  Pageable pageable);

    public Page<Marcados> findByMarcadorBiometricoIdmarcadorAndFechaGreaterThanEqualAndFechaLessThanEqualAndCodigo(
        Long idmarcador,LocalDate fechaInicio, LocalDate fechaFin, Integer codigo,  Pageable pageable);

    public Page<Marcados> findByMarcadorBiometricoIdmarcadorAndHoraGreaterThanEqualAndHoraLessThanEqual(
        Long idmarcador,LocalTime horaInicio, LocalTime horaFin,  Pageable pageable);
    
    public Page<Marcados> findByMarcadorBiometricoIdmarcadorAndHoraGreaterThanEqualAndHoraLessThanEqualAndCodigo(
        Long idmarcador,LocalTime horaInicio, LocalTime horaFin, Integer codigo, Pageable pageable);

    public Page<Marcados> findByMarcadorBiometricoIdmarcadorAndFechaGreaterThanEqualAndFechaLessThanEqualAndHoraGreaterThanEqualAndHoraLessThanEqualAndCodigo(
        Long idmarcador, LocalDate fechaInicio, LocalDate fechaFin, LocalTime horaInicio, LocalTime horaFin, Integer codigo, Pageable pageable);

    public Page<Marcados> findByMarcadorBiometricoIdmarcadorAndFechaGreaterThanEqualAndFechaLessThanEqualAndHoraGreaterThanEqualAndHoraLessThanEqual(
            Long idmarcador,LocalDate fechaInicio, LocalDate fechaFin, LocalTime horaInicio, LocalTime horaFin,  Pageable pageable);

    public Page<Marcados> findByCodigo(Integer codigo, Pageable pageable);

    public Page<Marcados> findByFechaGreaterThanEqualAndFechaLessThanEqual(LocalDate fechaInicio, LocalDate fechaFin,  Pageable pageable);

    public Page<Marcados> findByFechaGreaterThanEqualAndFechaLessThanEqualAndCodigo(LocalDate fechaInicio, LocalDate fechaFin, Integer codigo, Pageable pageable);

    public Page<Marcados> findByHoraGreaterThanEqualAndHoraLessThanEqual(LocalTime horaInicio, LocalTime horaFin, Pageable pageable);

    public Page<Marcados> findByHoraGreaterThanEqualAndHoraLessThanEqualAndCodigo(LocalTime horaInicio, LocalTime horaFin, Integer codigo, Pageable pageable);
    
    public Page<Marcados> findByFechaGreaterThanEqualAndFechaLessThanEqualAndHoraGreaterThanEqualAndHoraLessThanEqual(
            LocalDate fechaInicio, LocalDate fechaFin, LocalTime horaInicio, LocalTime horaFin, Pageable pageable);
    
    public Page<Marcados> findByFechaGreaterThanEqualAndFechaLessThanEqualAndHoraGreaterThanEqualAndHoraLessThanEqualAndCodigo(
                LocalDate fechaInicio, LocalDate fechaFin, LocalTime horaInicio, LocalTime horaFin, Integer codigo, Pageable pageable);
}
