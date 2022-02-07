package bo.gob.presidencia.appReloj.dao;

import java.time.LocalDate;
import java.time.LocalTime;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.presidencia.appReloj.entities.Marcados;

public interface IMarcadosDao extends JpaRepository<Marcados, Long>{
    /************************** */
        Page<Marcados> findAll(Pageable pageable);  
        
    /************************** */
        Page<Marcados> findByMarcadorBiometricoIdmarcador(Long idmarcador, Pageable pageable);      

        Page<Marcados> findByMarcadorBiometricoIdmarcadorAndCodigo(Long idmarcador, Integer codigo, Pageable pageable);

        Page<Marcados> findByMarcadorBiometricoIdmarcadorAndFechaGreaterThanEqualAndFechaLessThanEqual(
        Long idmarcador,LocalDate fechaInicio, LocalDate fechaFin,  Pageable pageable);

        Page<Marcados> findByMarcadorBiometricoIdmarcadorAndFechaGreaterThanEqualAndFechaLessThanEqualAndCodigo(
        Long idmarcador,LocalDate fechaInicio, LocalDate fechaFin, Integer codigo,  Pageable pageable);

        Page<Marcados> findByMarcadorBiometricoIdmarcadorAndHoraGreaterThanEqualAndHoraLessThanEqual(
        Long idmarcador,LocalTime horaInicio, LocalTime horaFin,  Pageable pageable);

        Page<Marcados> findByMarcadorBiometricoIdmarcadorAndHoraGreaterThanEqualAndHoraLessThanEqualAndCodigo(
        Long idmarcador,LocalTime horaInicio, LocalTime horaFin, Integer codigo, Pageable pageable);

        Page<Marcados> findByMarcadorBiometricoIdmarcadorAndFechaGreaterThanEqualAndFechaLessThanEqualAndHoraGreaterThanEqualAndHoraLessThanEqualAndCodigo(
        Long idmarcador, LocalDate fechaInicio, LocalDate fechaFin, LocalTime horaInicio, LocalTime horaFin, Integer codigo, Pageable pageable);

        Page<Marcados> findByMarcadorBiometricoIdmarcadorAndFechaGreaterThanEqualAndFechaLessThanEqualAndHoraGreaterThanEqualAndHoraLessThanEqual(
        Long idmarcador,LocalDate fechaInicio, LocalDate fechaFin, LocalTime horaInicio, LocalTime horaFin,  Pageable pageable);

        Page<Marcados> findByCodigo(Integer codigo, Pageable pageable);

        Page<Marcados> findByFechaGreaterThanEqualAndFechaLessThanEqual(LocalDate fechaInicio, LocalDate fechaFin,  Pageable pageable);

        Page<Marcados> findByFechaGreaterThanEqualAndFechaLessThanEqualAndCodigo(LocalDate fechaInicio, LocalDate fechaFin, Integer codigo, Pageable pageable);

        Page<Marcados> findByHoraGreaterThanEqualAndHoraLessThanEqual(LocalTime horaInicio, LocalTime horaFin, Pageable pageable);

        Page<Marcados> findByHoraGreaterThanEqualAndHoraLessThanEqualAndCodigo(LocalTime horaInicio, LocalTime horaFin, Integer codigo, Pageable pageable);

        Page<Marcados> findByFechaGreaterThanEqualAndFechaLessThanEqualAndHoraGreaterThanEqualAndHoraLessThanEqual(
                LocalDate fechaInicio, LocalDate fechaFin, LocalTime horaInicio, LocalTime horaFin, Pageable pageable);

        Page<Marcados> findByFechaGreaterThanEqualAndFechaLessThanEqualAndHoraGreaterThanEqualAndHoraLessThanEqualAndCodigo(
                LocalDate fechaInicio, LocalDate fechaFin, LocalTime horaInicio, LocalTime horaFin, Integer codigo, Pageable pageable);
}
