package bo.gob.bja.appReloj.services;

import java.util.List;

import bo.gob.bja.appReloj.entitiesSecondary.AsignacionHoraTO;

public interface IAsignacionHoraTOService {
    
    public List<AsignacionHoraTO> findAll();

    public AsignacionHoraTO findById(Long id);

    public AsignacionHoraTO save(AsignacionHoraTO asignacionHoraTO);

    public void delete(Long id);

    public List<AsignacionHoraTO> findAsignacionVigentesTO();
}
