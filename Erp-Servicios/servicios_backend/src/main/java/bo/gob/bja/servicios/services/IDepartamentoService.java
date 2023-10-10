package bo.gob.bja.servicios.services;

import bo.gob.bja.servicios.entities.Departamento;
import bo.gob.bja.servicios.entitiesDtos.DepartamentoDTO;
import java.util.List;

public interface IDepartamentoService {

    public List<DepartamentoDTO> departamentosActivos();
    public Departamento findById(Long idDepartamento);
}
