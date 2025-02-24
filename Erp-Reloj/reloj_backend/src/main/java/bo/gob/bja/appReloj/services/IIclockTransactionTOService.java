package bo.gob.bja.appReloj.services;

import java.time.LocalDate;
import java.util.List;

import bo.gob.bja.appReloj.dto.AsistenciaDto;
import bo.gob.bja.appReloj.dto.SumatoriaDto;
import bo.gob.bja.appReloj.entitiesSecondary.IclockTransactionTO;

public interface IIclockTransactionTOService {
    
    public List<IclockTransactionTO> findAll();

    public IclockTransactionTO findById(Long id);

    public IclockTransactionTO save(IclockTransactionTO iclockTransactionTO);

    public void delete(Long id);

    public List<AsistenciaDto> listaAsistenciaByEmpleado(LocalDate fechaInicioParametro, LocalDate fechaFinParametro, String codEmpParametro);

    public SumatoriaDto listSumatoriaTO(LocalDate fechaInicioParametro, LocalDate fechaFinParametro,String codEmpParametro);
}
