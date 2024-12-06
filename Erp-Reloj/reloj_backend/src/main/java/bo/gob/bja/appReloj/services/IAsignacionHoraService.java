package bo.gob.bja.appReloj.services;

import java.util.List;

import bo.gob.bja.appReloj.entitiesSecondary.AsignacionHora;

public interface IAsignacionHoraService {
    
    public List<AsignacionHora> findAll();

    public AsignacionHora findById(Long id);

    public AsignacionHora save(AsignacionHora asignacionHora);

    public void delete(Long id);

    public List<AsignacionHora> findAsignacionVigentes();
}
