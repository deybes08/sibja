package bo.gob.bja.appReloj.implement;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.appReloj.daoSecondary.IIclockTransactionDao;
import bo.gob.bja.appReloj.dto.AsistenciaDto;
import bo.gob.bja.appReloj.dto.SumatoriaDto;
import bo.gob.bja.appReloj.entitiesSecondary.IclockTransaction;
import bo.gob.bja.appReloj.services.IIclockTransactionService;

@Service
public class IclockTransactionServiceImpl implements IIclockTransactionService{
    
    @Autowired
    private IIclockTransactionDao iclockTransactionDao;

    @Override
    @Transactional(readOnly = true)
    public List<IclockTransaction> findAll() {
        return (List<IclockTransaction>) iclockTransactionDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public IclockTransaction findById(Long id) {
        return iclockTransactionDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public IclockTransaction save(IclockTransaction iclockTransaction) {
        return iclockTransactionDao.save(iclockTransaction);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        iclockTransactionDao.deleteById(id);
    }

    @Override
    public List<IclockTransaction> listaMarcadosByPersonaAndFecha(String empCode, LocalDate fechaInicio,
            LocalDate fechaFin) {
        return iclockTransactionDao.listaMarcadosByPersonaAndFecha(empCode, fechaInicio, fechaFin);
    }

    @Override
    public List<AsistenciaDto> listaAsistenciaByEmpleado(LocalDate fechaInicioParametro, LocalDate fechaFinParametro,
            String codEmpParametro) {
        
        List<Object[]> datos = iclockTransactionDao.listaAsistenciaByEmpleado(fechaInicioParametro, fechaFinParametro, codEmpParametro);
        List<AsistenciaDto> asistencias = new ArrayList<>();

        for (Object[] objeto : datos) {
            AsistenciaDto asistencia = new AsistenciaDto();

            asistencia.setFechaSerie(LocalDate.parse(objeto[0].toString()));
            asistencia.setCodEmp(objeto[1] != null ? objeto[1].toString(): null);
            asistencia.setEmpCod(objeto[3] != null ? objeto[3].toString(): null);
            asistencia.setId(((Number) objeto[2]).longValue());
            asistencia.setNombreCompleto(objeto[4] != null ? objeto[4].toString(): null);
            asistencia.setPunchTime(objeto[5] != null ? LocalDate.parse(objeto[5].toString()): null);
            asistencia.setTipo(objeto[6] != null ? objeto[6].toString(): null);
            asistencia.setHoraEntrada(objeto[7] != null ? LocalTime.parse(objeto[7].toString()): null);
            asistencia.setHoraSalida(objeto[8] != null ? LocalTime.parse(objeto[8].toString()): null);
            asistencia.setTolerancia(objeto[9] != null ? Integer.parseInt(objeto[9].toString()): null);
            asistencia.setEntrada(objeto[10] != null ? objeto[10].toString(): null);
            asistencia.setSalida(objeto[11] != null ? objeto[11].toString(): null);
            asistencia.setAtraso(objeto[12] != null ? LocalTime.parse(objeto[12].toString()): null);
            asistencia.setObservacion(objeto[13] != null ? objeto[13].toString(): null);
            asistencia.setAusencia(objeto[14] != null ? LocalTime.parse(objeto[14].toString()): null);
            asistencia.setJustificacion(objeto[15] != null ? objeto[15].toString(): null);
            asistencia.setJornada(objeto[16] != null ? LocalTime.parse(objeto[16].toString()): null);

            asistencias.add(asistencia);
        }
        return asistencias;
    }

    @Override
    public SumatoriaDto listSumatoria(LocalDate fechaInicioParametro, LocalDate fechaFinParametro,
            String codEmpParametro) {
        
        Object[] dato = (Object[]) iclockTransactionDao.listSumatoria(fechaInicioParametro, fechaFinParametro, codEmpParametro);

        SumatoriaDto sumatoria = new SumatoriaDto();

        if(dato != null && dato.length == 1) {

            // TODO Extrayendo un array del array dato
            Object[] resultado = (Object[]) dato[0];

            if(resultado != null && resultado.length == 3) {

                sumatoria.setEmpCode(resultado[0].toString());
                sumatoria.setAtraso(resultado[1].toString());
                sumatoria.setJornada(resultado[2].toString());
            }
        }

        return sumatoria;
    }
}
