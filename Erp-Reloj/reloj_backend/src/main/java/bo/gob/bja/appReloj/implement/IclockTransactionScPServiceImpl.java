package bo.gob.bja.appReloj.implement;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.appReloj.daoSecondary.IIclockTransactionScPDao;
import bo.gob.bja.appReloj.dto.AsistenciaDto;
import bo.gob.bja.appReloj.entitiesSecondary.IclockTransactionScp;
import bo.gob.bja.appReloj.services.IIclockTransactionScPService;

@Service
public class IclockTransactionScPServiceImpl implements IIclockTransactionScPService{
    
    @Autowired
    private IIclockTransactionScPDao iclockTransactionScPDao;

    @Override
    @Transactional(readOnly = true)
    public List<IclockTransactionScp> findAll() {
        return (List<IclockTransactionScp>) iclockTransactionScPDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public IclockTransactionScp findById(Long id) {
        return iclockTransactionScPDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public IclockTransactionScp save(IclockTransactionScp iclockTransactionScp) {
        return iclockTransactionScPDao.save(iclockTransactionScp);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        iclockTransactionScPDao.deleteById(id);
    }

    @Override
    public List<AsistenciaDto> listaAsistenciaByEmpleado(LocalDate fechaInicioParametro, LocalDate fechaFinParametro,
            String codEmpParametro) {
        
        List<Object[]> datos = iclockTransactionScPDao.listaAsistenciaByEmpleadoScP(fechaInicioParametro, fechaFinParametro, codEmpParametro);
        List<AsistenciaDto> asistencias = new ArrayList<>();

        for (Object[] objeto : datos) {
            AsistenciaDto asistencia = new AsistenciaDto();
            
            asistencia.setFechaSerie(LocalDate.parse(objeto[0].toString()));
            asistencia.setEmpCod(objeto[1] != null ? objeto[1].toString(): null);
            asistencia.setNombreCompleto(objeto[2] != null ? objeto[2].toString(): null);
            asistencia.setPunchTime(objeto[3] != null ? LocalDate.parse(objeto[3].toString()): null);
            asistencia.setTipo(objeto[4] != null ? objeto[4].toString(): null);
            asistencia.setHoraEntrada(objeto[5] != null ? LocalTime.parse(objeto[5].toString()): null);
            asistencia.setHoraSalida(objeto[6] != null ? LocalTime.parse(objeto[6].toString()): null);
            asistencia.setTolerancia(objeto[7] != null ? Integer.parseInt(objeto[7].toString()): null);
            asistencia.setEntrada(objeto[8] != null ? objeto[8].toString(): null);
            asistencia.setSalida(objeto[9] != null ? objeto[9].toString(): null);
            asistencia.setAtraso(objeto[10] != null ? LocalTime.parse(objeto[10].toString()): null);
            asistencia.setObservacion(objeto[11] != null ? objeto[11].toString(): null);
            asistencia.setAusencia(objeto[12] != null ? LocalTime.parse(objeto[12].toString()): null);
            asistencia.setJustificacion(objeto[13] != null ? objeto[13].toString(): null);
            asistencia.setJornada(objeto[14] != null ? LocalTime.parse(objeto[14].toString()): null);

            asistencias.add(asistencia);
        }
        return asistencias;
    }
}
