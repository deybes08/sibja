package bo.gob.bja.appReloj.services;

import java.time.LocalDate;
import java.util.List;

import bo.gob.bja.appReloj.dto.AsistenciaDto;
import bo.gob.bja.appReloj.dto.SumatoriaDto;
import bo.gob.bja.appReloj.entitiesSecondary.IclockTransactionScp;

public interface IIclockTransactionScPService {
    
    public List<IclockTransactionScp> findAll();

    public IclockTransactionScp findById(Long id);

    public IclockTransactionScp save(IclockTransactionScp iclockTransactionScp);

    public void delete(Long id);

    public List<AsistenciaDto> listaAsistenciaByEmpleado(LocalDate fechaInicioParametro, LocalDate fechaFinParametro, String codEmpParametro);

    public SumatoriaDto listSumatoriaScP(LocalDate fechaInicioParametro, LocalDate fechaFinParametro,String codEmpParametro);
}
