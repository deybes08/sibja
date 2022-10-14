package bo.gob.bja.pbja.services;

import java.util.List;

import bo.gob.bja.pbja.entitiesSecondary.MadresSuppvMigracion;

public interface IMadresSuppvMigracionService {
    
    public List<MadresSuppvMigracion> buscaGestanteSuppvMigrado(Long id);

    public int actualizaGestanteSuppvMigrado(Long idMadreSuppv, Long idMadre);
}
