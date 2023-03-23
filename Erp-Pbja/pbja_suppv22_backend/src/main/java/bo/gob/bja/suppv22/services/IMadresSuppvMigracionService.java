package bo.gob.bja.suppv22.services;

import java.util.Date;
import java.util.List;

import bo.gob.bja.suppv22.entitiesSecondary.MadresSuppvMigracion;

public interface IMadresSuppvMigracionService {
    
    public List<MadresSuppvMigracion> buscaGestanteSuppvMigrado(Long id);

    public int actualizaGestanteSuppvMigrado(String fum, Long idMadre);
}
