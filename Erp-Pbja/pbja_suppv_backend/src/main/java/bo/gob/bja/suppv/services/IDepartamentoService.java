package bo.gob.bja.suppv.services;

import bo.gob.bja.suppv.entities.Departamento;
import java.util.List;

public interface IDepartamentoService {

    public Departamento findById(Long id);
    
    public List<Departamento> departamentosAsignados(Long idusuario);
    
    public Departamento departamentosBaseTrabajo(Long idusuario);
}
