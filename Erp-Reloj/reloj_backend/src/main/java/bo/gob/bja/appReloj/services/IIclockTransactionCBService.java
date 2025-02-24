package bo.gob.bja.appReloj.services;

import java.time.LocalDate;
import java.util.List;

import bo.gob.bja.appReloj.dto.AsistenciaDto;
import bo.gob.bja.appReloj.dto.SumatoriaDto;
import bo.gob.bja.appReloj.entitiesSecondary.IclockTransactionCB;

public interface IIclockTransactionCBService {
    
    public List<IclockTransactionCB> findAll();

    public IclockTransactionCB findById(Long id);

    public IclockTransactionCB save(IclockTransactionCB iclockTransactionCB);

    public void delete(Long id);

    public List<AsistenciaDto> listaAsistenciaByEmpleado(LocalDate fechaInicioParametro, LocalDate fechaFinParametro, String codEmpParametro);

    public SumatoriaDto listSumatoriaCB(LocalDate fechaInicioParametro, LocalDate fechaFinParametro,String codEmpParametro);
}
