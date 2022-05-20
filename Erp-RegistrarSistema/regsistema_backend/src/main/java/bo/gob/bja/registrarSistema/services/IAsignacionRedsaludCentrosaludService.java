package bo.gob.bja.registrarSistema.services;

import java.util.List;

import bo.gob.bja.registrarSistema.entities.AsignacionRedsaludCentrosalud;
import bo.gob.bja.registrarSistema.entities.CentroSalud;

public interface IAsignacionRedsaludCentrosaludService {
    
    public AsignacionRedsaludCentrosalud findById(Long id);

    public AsignacionRedsaludCentrosalud save(AsignacionRedsaludCentrosalud asignacionRedsaludCentrosalud);

    public List<AsignacionRedsaludCentrosalud> findByCentroSaludOrderByEstadoDesc(CentroSalud centroSalud);

    public AsignacionRedsaludCentrosalud findByCentroSaludAndEstadoTrue(CentroSalud centroSalud);
}
