package bo.gob.bja.registrarSistema.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import bo.gob.bja.registrarSistema.dao.IAsignacionRedsaludMunicipioDao;
import bo.gob.bja.registrarSistema.entities.AsignacionRedsaludMunicipio;
import bo.gob.bja.registrarSistema.entities.RedSalud;
import bo.gob.bja.registrarSistema.services.IAsignacionRedsaludMunicipioService;

@Service
public class AsignacionRedsaludMunicipioServiceImpl implements IAsignacionRedsaludMunicipioService{
    
    @Autowired
    private IAsignacionRedsaludMunicipioDao asignacionRedsaludMunicipioDao;

    @Override
    public AsignacionRedsaludMunicipio findById(Long id) {
        return asignacionRedsaludMunicipioDao.findById(id).orElse(null);
    }

    @Override
    public AsignacionRedsaludMunicipio save(AsignacionRedsaludMunicipio asignacionRedsaludCentrosalud) {
        return asignacionRedsaludMunicipioDao.save(asignacionRedsaludCentrosalud);
    }

    @Override
    public List<AsignacionRedsaludMunicipio> findByRedSalud(RedSalud redSalud) {
        return asignacionRedsaludMunicipioDao.findByRedSalud(redSalud);
    }
}
