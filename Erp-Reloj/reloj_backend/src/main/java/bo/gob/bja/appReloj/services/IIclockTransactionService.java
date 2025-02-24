package bo.gob.bja.appReloj.services;

import java.time.LocalDate;
import java.util.List;

import bo.gob.bja.appReloj.dto.AsistenciaDto;
import bo.gob.bja.appReloj.dto.SumatoriaDto;
import bo.gob.bja.appReloj.entitiesSecondary.IclockTransaction;

public interface IIclockTransactionService {
    
    public List<IclockTransaction> findAll();

    public IclockTransaction findById(Long id);

    public IclockTransaction save(IclockTransaction iclockTransaction);

    public void delete(Long id);

    public List<IclockTransaction> listaMarcadosByPersonaAndFecha(String empCode, LocalDate fechaInicio, LocalDate fechaFin);

    public List<AsistenciaDto> listaAsistenciaByEmpleado(LocalDate fechaInicioParametro, LocalDate fechaFinParametro, String codEmpParametro);

    public SumatoriaDto listSumatoria(LocalDate fechaInicioParametro, LocalDate fechaFinParametro,String codEmpParametro);
}
