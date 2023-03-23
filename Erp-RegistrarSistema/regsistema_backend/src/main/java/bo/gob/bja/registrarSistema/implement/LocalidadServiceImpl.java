package bo.gob.bja.registrarSistema.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.registrarSistema.dao.ILocalidadDao;
import bo.gob.bja.registrarSistema.entities.Localidad;
import bo.gob.bja.registrarSistema.entities.Municipio;
import bo.gob.bja.registrarSistema.services.ILocalidadService;

@Service
public class LocalidadServiceImpl implements ILocalidadService{
    
    @Autowired
    private ILocalidadDao localidadDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<Localidad> findAll(){
        return (List<Localidad>) localidadDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Localidad findById(Long id) {
        return localidadDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public Localidad save(Localidad localidad) {
        return localidadDao.save(localidad);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        localidadDao.deleteById(id);
    }

    @Override
    public Page<Localidad> findByDescripcionAndMunicipio(String descripcion, Municipio municipio,
            Pageable pageable) {
        return localidadDao.findByDescripcionAndMunicipio(descripcion, municipio, pageable);
    }

    @Override
    public List<Localidad> findByMunicipioAndEstadoTrue(Municipio municipio) {
        return localidadDao.findByMunicipioAndEstadoTrue(municipio);
    }
}
