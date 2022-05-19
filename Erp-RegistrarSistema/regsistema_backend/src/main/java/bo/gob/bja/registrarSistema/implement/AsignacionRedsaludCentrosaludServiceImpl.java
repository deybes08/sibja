package bo.gob.bja.registrarSistema.implement;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.registrarSistema.dao.IAsignacionRedsaludCentrosaludDao;
import bo.gob.bja.registrarSistema.entities.AsignacionRedsaludCentrosalud;
import bo.gob.bja.registrarSistema.services.IAsignacionRedsaludCentrosaludService;

@Service
public class AsignacionRedsaludCentrosaludServiceImpl implements IAsignacionRedsaludCentrosaludService {
    
    @Autowired
    private IAsignacionRedsaludCentrosaludDao asignacionRedsaludCentrosaludDao;

    @Override
    @Transactional
    public AsignacionRedsaludCentrosalud save(AsignacionRedsaludCentrosalud asignacionRedsaludCentrosalud) {
        return asignacionRedsaludCentrosaludDao.save(asignacionRedsaludCentrosalud);
    }
}
