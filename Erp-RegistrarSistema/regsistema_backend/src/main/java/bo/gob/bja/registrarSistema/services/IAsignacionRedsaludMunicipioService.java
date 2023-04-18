package bo.gob.bja.registrarSistema.services;

import java.util.List;

import bo.gob.bja.registrarSistema.entities.AsignacionRedsaludMunicipio;
import bo.gob.bja.registrarSistema.entities.RedSalud;

public interface IAsignacionRedsaludMunicipioService {
    
    public AsignacionRedsaludMunicipio findById(Long id);

    public AsignacionRedsaludMunicipio save(AsignacionRedsaludMunicipio asignacionRedsaludCentrosalud);

    public List<AsignacionRedsaludMunicipio> findByRedSalud(RedSalud redSalud);
}
