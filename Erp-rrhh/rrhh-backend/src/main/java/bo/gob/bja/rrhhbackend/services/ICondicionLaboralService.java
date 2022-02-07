package bo.gob.presidencia.rrhhbackend.services;

import java.util.List;

import bo.gob.presidencia.rrhhbackend.entities.CondicionLaboral;
import bo.gob.presidencia.rrhhbackend.entities.FilePersonal;

public interface ICondicionLaboralService {
    
    public List<CondicionLaboral> findAll();

    public CondicionLaboral findById(Long id);

    public CondicionLaboral save(CondicionLaboral condicionLaboral);

    public void delete(Long id);

    public CondicionLaboral findByFilePersonalAndEstadoTrue(FilePersonal filepersonal);
}
