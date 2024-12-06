package bo.gob.bja.appReloj.services;

import java.util.List;

import bo.gob.bja.appReloj.entitiesSecondary.AsignacionHoraCB;

public interface IAsignacionHoraCBService {
    
    public List<AsignacionHoraCB> findAll();

    public AsignacionHoraCB findById(Long id);

    public AsignacionHoraCB save(AsignacionHoraCB asignacionHoraCB);

    public void delete(Long id);

    public List<AsignacionHoraCB> findAsignacionVigentesCB();
}
