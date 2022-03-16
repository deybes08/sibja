package bo.gob.bja.registrarSistema.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.registrarSistema.dao.IAsignacionRedsaludCentrosaludDao;
import bo.gob.bja.registrarSistema.entities.AsignacionRedsaludCentrosalud;
import bo.gob.bja.registrarSistema.entities.CentroSalud;
import bo.gob.bja.registrarSistema.entities.RedSalud;
import bo.gob.bja.registrarSistema.services.IAsignacionRedsaludCentrosaludService;

@Service
public class AsignacionRedsaludCentrosaludServiceImpl implements IAsignacionRedsaludCentrosaludService{
    
    @Autowired
    private IAsignacionRedsaludCentrosaludDao asignacionRedsaludCentroSaludDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<AsignacionRedsaludCentrosalud> findAll(){
        return (List<AsignacionRedsaludCentrosalud>) asignacionRedsaludCentroSaludDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public AsignacionRedsaludCentrosalud findById(Long id) {
        return asignacionRedsaludCentroSaludDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public AsignacionRedsaludCentrosalud save(AsignacionRedsaludCentrosalud asignacionRedsaludCentrosalud) {
        return asignacionRedsaludCentroSaludDao.save(asignacionRedsaludCentrosalud);
    }

    @Override
    public List<AsignacionRedsaludCentrosalud> findByRedSaludAndEstadoTrue(RedSalud redSalud) {
        return asignacionRedsaludCentroSaludDao.findByRedSaludAndEstadoTrue(redSalud);
    }

    @Override
    public AsignacionRedsaludCentrosalud findByCentroSaludAndRedSaludAndEstadoFalse(CentroSalud centroSalud,
            RedSalud redSalud) {
        return asignacionRedsaludCentroSaludDao.findByCentroSaludAndRedSaludAndEstadoFalse(centroSalud, redSalud);
    }
}
