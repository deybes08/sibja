package bo.gob.presidencia.appReloj.implement;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.presidencia.appReloj.dao.IMarcadosDao;
import bo.gob.presidencia.appReloj.entities.Marcados;
import bo.gob.presidencia.appReloj.services.IMarcadosService;

@Service
public class MarcadosServiceImpl implements IMarcadosService{
    
    @Autowired
    private IMarcadosDao marcadosDao;

    @Override
    @Transactional(readOnly = true)
    public List<Marcados> findByAll() {
        return (List<Marcados>) marcadosDao.findAll();
    }
    //p
    @Override
    @Transactional(readOnly = true)
    public Marcados findById(Long id) {
        return marcadosDao.findById(id).orElse(null);
    }
/**************** */
    @Override
    @Transactional(readOnly = true)
    public Page<Marcados> findByMarcadoresBiometricos(Pageable pageable) {
        return marcadosDao.findAll(pageable);
    }
/**************** */
    @Override
    @Transactional(readOnly = true)
    public Page<Marcados> findByMarcadorBiometrico(Long idmarcador, Pageable pageable) {
        return marcadosDao.findByMarcadorBiometricoIdmarcador(idmarcador, pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Marcados> findByMarcadorBiometricoIdmarcadorAndCodigo(Long idmarcador, Integer codigo, Pageable pageable) {
        return marcadosDao.findByMarcadorBiometricoIdmarcadorAndCodigo(idmarcador, codigo, pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Marcados> findByMarcadorBiometricoIdmarcadorAndFechaGreaterThanEqualAndFechaLessThanEqual(Long idmarcador,LocalDate fechaInicio, LocalDate fechaFin,  Pageable pageable) {
        return marcadosDao.findByMarcadorBiometricoIdmarcadorAndFechaGreaterThanEqualAndFechaLessThanEqual(idmarcador, fechaInicio, fechaFin, pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Marcados> findByMarcadorBiometricoIdmarcadorAndFechaGreaterThanEqualAndFechaLessThanEqualAndCodigo(Long idmarcador,LocalDate fechaInicio, LocalDate fechaFin, Integer codigo,  Pageable pageable) {
        return marcadosDao.findByMarcadorBiometricoIdmarcadorAndFechaGreaterThanEqualAndFechaLessThanEqualAndCodigo(idmarcador, fechaInicio, fechaFin, codigo, pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Marcados> findByMarcadorBiometricoIdmarcadorAndHoraGreaterThanEqualAndHoraLessThanEqual(Long idmarcador,LocalTime horaInicio, LocalTime horaFin,  Pageable pageable) {
        return marcadosDao.findByMarcadorBiometricoIdmarcadorAndHoraGreaterThanEqualAndHoraLessThanEqual(idmarcador, horaInicio, horaFin, pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Marcados> findByMarcadorBiometricoIdmarcadorAndHoraGreaterThanEqualAndHoraLessThanEqualAndCodigo(Long idmarcador,LocalTime horaInicio, LocalTime horaFin, Integer codigo, Pageable pageable) {
        return marcadosDao.findByMarcadorBiometricoIdmarcadorAndHoraGreaterThanEqualAndHoraLessThanEqualAndCodigo(idmarcador, horaInicio, horaFin, codigo, pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Marcados> findByMarcadorBiometricoIdmarcadorAndFechaGreaterThanEqualAndFechaLessThanEqualAndHoraGreaterThanEqualAndHoraLessThanEqualAndCodigo(
        Long idmarcador, LocalDate fechaInicio, LocalDate fechaFin, LocalTime horaInicio, LocalTime horaFin, Integer codigo, Pageable pageable) {
        return marcadosDao.findByMarcadorBiometricoIdmarcadorAndFechaGreaterThanEqualAndFechaLessThanEqualAndHoraGreaterThanEqualAndHoraLessThanEqualAndCodigo(
            idmarcador, fechaInicio, fechaFin, horaInicio, horaFin, codigo, pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Marcados> findByMarcadorBiometricoIdmarcadorAndFechaGreaterThanEqualAndFechaLessThanEqualAndHoraGreaterThanEqualAndHoraLessThanEqual(
        Long idmarcador, LocalDate fechaInicio, LocalDate fechaFin, LocalTime horaInicio, LocalTime horaFin, Pageable pageable) {
        return marcadosDao.findByMarcadorBiometricoIdmarcadorAndFechaGreaterThanEqualAndFechaLessThanEqualAndHoraGreaterThanEqualAndHoraLessThanEqual(
            idmarcador, fechaInicio, fechaFin, horaInicio, horaFin, pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Marcados> findByCodigo(Integer codigo, Pageable pageable) {
        return marcadosDao.findByCodigo(codigo, pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Marcados> findByFechaGreaterThanEqualAndFechaLessThanEqual(LocalDate fechaInicio, LocalDate fechaFin, Pageable pageable) {
        return marcadosDao.findByFechaGreaterThanEqualAndFechaLessThanEqual(fechaInicio, fechaFin, pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Marcados> findByFechaGreaterThanEqualAndFechaLessThanEqualAndCodigo(LocalDate fechaInicio, LocalDate fechaFin, Integer codigo, Pageable pageable) {
        return marcadosDao.findByFechaGreaterThanEqualAndFechaLessThanEqualAndCodigo(fechaInicio, fechaFin, codigo, pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Marcados> findByHoraGreaterThanEqualAndHoraLessThanEqual(LocalTime horaInicio, LocalTime horaFin, Pageable pageable) {
        return marcadosDao.findByHoraGreaterThanEqualAndHoraLessThanEqual(horaInicio, horaFin, pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Marcados> findByHoraGreaterThanEqualAndHoraLessThanEqualAndCodigo(LocalTime horaInicio, LocalTime horaFin, Integer codigo, Pageable pageable) {
        return marcadosDao.findByHoraGreaterThanEqualAndHoraLessThanEqualAndCodigo(horaInicio, horaFin, codigo, pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Marcados> findByFechaGreaterThanEqualAndFechaLessThanEqualAndHoraGreaterThanEqualAndHoraLessThanEqual(
        LocalDate fechaInicio, LocalDate fechaFin, LocalTime horaInicio, LocalTime horaFin, Pageable pageable) {
        return marcadosDao.findByFechaGreaterThanEqualAndFechaLessThanEqualAndHoraGreaterThanEqualAndHoraLessThanEqual(
            fechaInicio, fechaFin, horaInicio, horaFin, pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Marcados> findByFechaGreaterThanEqualAndFechaLessThanEqualAndHoraGreaterThanEqualAndHoraLessThanEqualAndCodigo(
        LocalDate fechaInicio, LocalDate fechaFin, LocalTime horaInicio, LocalTime horaFin, Integer codigo, Pageable pageable) {
        return marcadosDao.findByFechaGreaterThanEqualAndFechaLessThanEqualAndHoraGreaterThanEqualAndHoraLessThanEqualAndCodigo(
            fechaInicio, fechaFin, horaInicio, horaFin, codigo, pageable);
    }
}
