package bo.gob.bja.appReloj.services;

import java.util.List;

import bo.gob.bja.appReloj.entitiesSecondary.AsignacionHoraSp;

public interface IAsignacionHoraSpService {
    
    public List<AsignacionHoraSp> findAll();

    public AsignacionHoraSp findById(Long id);

    public AsignacionHoraSp save(AsignacionHoraSp asignacionHoraSp);

    public void delete(Long id);

    public List<AsignacionHoraSp> findAsignacionVigentesSp();
}
