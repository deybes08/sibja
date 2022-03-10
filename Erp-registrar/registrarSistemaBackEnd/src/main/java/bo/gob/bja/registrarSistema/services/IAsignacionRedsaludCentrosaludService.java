package bo.gob.bja.registrarSistema.services;

import java.util.List;

import bo.gob.bja.registrarSistema.entities.AsignacionRedsaludCentrosalud;

public interface IAsignacionRedsaludCentrosaludService {
    
    public List<AsignacionRedsaludCentrosalud> findAll();

    public AsignacionRedsaludCentrosalud findById(Long id);

    public AsignacionRedsaludCentrosalud save(AsignacionRedsaludCentrosalud asignacionRedsaludCentrosalud);
}
