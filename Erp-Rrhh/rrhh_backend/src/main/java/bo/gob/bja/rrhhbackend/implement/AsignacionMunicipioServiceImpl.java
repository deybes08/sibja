package bo.gob.bja.rrhhbackend.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.rrhhbackend.dao.IAsignacionMunicipioDao;
import bo.gob.bja.rrhhbackend.entities.AsignacionMunicipio;
import bo.gob.bja.rrhhbackend.services.IAsignacionMunicipioService;

@Service
public class AsignacionMunicipioServiceImpl implements IAsignacionMunicipioService{
    
    @Autowired
    private IAsignacionMunicipioDao asignacionMunicipioDao;

    @Override
    @Transactional(readOnly = true)
    public AsignacionMunicipio findById(Long id) {
        return asignacionMunicipioDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public AsignacionMunicipio save(AsignacionMunicipio asignacionMunicipio) {
        return asignacionMunicipioDao.save(asignacionMunicipio);
    }

    @Override
    public List<AsignacionMunicipio> findMunicipiosAsignadosMemorandum(Long idMemorandum) {
        return asignacionMunicipioDao.findMunicipiosAsignadosMemorandum(idMemorandum);
    }

    @Override
    public void actulaizarItemMunicipio(Long idMunicipio, Long idMemorandum, Long idDetalleOrganigrama) {
        asignacionMunicipioDao.actulaizarItemMunicipio(idMunicipio, idMemorandum, idDetalleOrganigrama);
    }

    @Override
    public List<AsignacionMunicipio> getMunicipiosActivos(Long idMemorandum) {
        return asignacionMunicipioDao.getMunicipiosActivos(idMemorandum);
    }
}
