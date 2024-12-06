package bo.gob.bja.appReloj.services;

import java.util.List;

import bo.gob.bja.appReloj.entitiesSecondary.AsignacionHoraScP;

public interface IAsignacionHoraScPService {
    
    public List<AsignacionHoraScP> findAll();

    public AsignacionHoraScP findById(Long id);

    public AsignacionHoraScP save(AsignacionHoraScP asignacionHoraScP);

    public void delete(Long id);

    public List<AsignacionHoraScP> findAsignacionVigentesScP();
}
