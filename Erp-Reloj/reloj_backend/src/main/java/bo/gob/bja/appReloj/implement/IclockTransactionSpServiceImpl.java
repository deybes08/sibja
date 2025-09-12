package bo.gob.bja.appReloj.implement;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.appReloj.daoSecondary.IIclockTransactionSpDao;
import bo.gob.bja.appReloj.dto.AsistenciaDto;
import bo.gob.bja.appReloj.dto.SumatoriaDto;
import bo.gob.bja.appReloj.entitiesSecondary.IclockTransactionSp;
import bo.gob.bja.appReloj.services.IIclockTransactionSpService;

@Service
public class IclockTransactionSpServiceImpl implements IIclockTransactionSpService{
    
    @Autowired
    private IIclockTransactionSpDao iclockTransactionSpDao;

    @Override
    @Transactional(readOnly = true)
    public List<IclockTransactionSp> findAll() {
        return (List<IclockTransactionSp>) iclockTransactionSpDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public IclockTransactionSp findById(Long id) {
        return iclockTransactionSpDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public IclockTransactionSp save(IclockTransactionSp personnelEmployeeSp) {
        return iclockTransactionSpDao.save(personnelEmployeeSp);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        iclockTransactionSpDao.deleteById(id);
    }

    @Override
    public List<AsistenciaDto> listaAsistenciaByEmpleado(LocalDate fechaInicioParametro, LocalDate fechaFinParametro,
            String codEmpParametro) {
        
        List<Object[]> datos = iclockTransactionSpDao.listaAsistenciaByEmpleadoSp(fechaInicioParametro, fechaFinParametro, codEmpParametro);
        
        List<AsistenciaDto> asistencias = new ArrayList<>();

        for (Object[] objeto : datos) {
            AsistenciaDto asistencia = new AsistenciaDto();
            
            asistencia.setFechaSerie(LocalDate.parse(objeto[0].toString()));
            asistencia.setCodEmp(objeto[1] != null ? objeto[1].toString(): null);

            if (objeto[2] != null && objeto[2] instanceof Number) {
                asistencia.setId(((Number) objeto[2]).longValue());
            } else if (objeto[2] != null && objeto[2].toString().matches("-?\\d+")) { // If it's a String that looks like a number
                asistencia.setId(Long.parseLong(objeto[2].toString()));
            } else {
                asistencia.setId(null);
            }
            
            asistencia.setEmpCod(objeto[3] != null ? objeto[3].toString(): null);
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
    public SumatoriaDto listSumatoriaSP(LocalDate fechaInicioParametro, LocalDate fechaFinParametro,
            String codEmpParametro) {
        
        Object[] dato = (Object[]) iclockTransactionSpDao.listSumatoriaSP(fechaInicioParametro, fechaFinParametro, codEmpParametro);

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
