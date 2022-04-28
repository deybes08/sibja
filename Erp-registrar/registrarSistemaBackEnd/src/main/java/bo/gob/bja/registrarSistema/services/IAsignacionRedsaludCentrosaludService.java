package bo.gob.bja.registrarSistema.services;

import java.util.List;

import bo.gob.bja.registrarSistema.entities.AsignacionRedsaludCentrosalud;
import bo.gob.bja.registrarSistema.entities.CentroSalud;
import bo.gob.bja.registrarSistema.entities.RedSalud;

public interface IAsignacionRedsaludCentrosaludService {
    
    public List<AsignacionRedsaludCentrosalud> findAll();

    public AsignacionRedsaludCentrosalud findById(Long id);

    public AsignacionRedsaludCentrosalud save(AsignacionRedsaludCentrosalud asignacionRedsaludCentrosalud);

    public List<AsignacionRedsaludCentrosalud> findByRedSaludAndEstadoTrue(RedSalud redSalud);

    public AsignacionRedsaludCentrosalud findByCentroSaludAndRedSaludAndEstadoFalse(CentroSalud centroSalud, RedSalud redSalud);
}
