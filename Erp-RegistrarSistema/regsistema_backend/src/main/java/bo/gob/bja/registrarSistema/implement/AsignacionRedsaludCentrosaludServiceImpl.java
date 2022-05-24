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
public class AsignacionRedsaludCentrosaludServiceImpl implements IAsignacionRedsaludCentrosaludService {
    
    @Autowired
    private IAsignacionRedsaludCentrosaludDao asignacionRedsaludCentrosaludDao;

    @Override
    @Transactional
    public AsignacionRedsaludCentrosalud save(AsignacionRedsaludCentrosalud asignacionRedsaludCentrosalud) {
        return asignacionRedsaludCentrosaludDao.save(asignacionRedsaludCentrosalud);
    }

    @Override
    public List<AsignacionRedsaludCentrosalud> findByCentroSaludOrderByEstadoDesc(CentroSalud centroSalud) {
        return asignacionRedsaludCentrosaludDao.findByCentroSaludOrderByEstadoDesc(centroSalud);
    }

    @Override
    public AsignacionRedsaludCentrosalud findByCentroSaludAndEstadoTrue(CentroSalud centroSalud) {
        return asignacionRedsaludCentrosaludDao.findByCentroSaludAndEstadoTrue(centroSalud);
    }

    @Override
    public AsignacionRedsaludCentrosalud findById(Long id) {
        return asignacionRedsaludCentrosaludDao.findById(id).orElse(null);
    }

    @Override
    public List<AsignacionRedsaludCentrosalud> findByRedSaludAndEstadoTrue(RedSalud redSalud) {
        return asignacionRedsaludCentrosaludDao.findByRedSaludAndEstadoTrue(redSalud);
    }
}
