package bo.gob.bja.appReloj.services;

import java.time.LocalDate;
import java.util.List;

import bo.gob.bja.appReloj.dto.AsistenciaDto;
import bo.gob.bja.appReloj.dto.SumatoriaDto;
import bo.gob.bja.appReloj.entitiesSecondary.IclockTransactionSp;

public interface IIclockTransactionSpService {
    
    public List<IclockTransactionSp> findAll();

    public IclockTransactionSp findById(Long id);

    public IclockTransactionSp save(IclockTransactionSp iclockTransactionSp);

    public void delete(Long id);

    public List<AsistenciaDto> listaAsistenciaByEmpleado(LocalDate fechaInicioParametro, LocalDate fechaFinParametro, String codEmpParametro);

    public SumatoriaDto listSumatoriaSP(LocalDate fechaInicioParametro, LocalDate fechaFinParametro,String codEmpParametro);
}
