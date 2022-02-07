package bo.gob.presidencia.registrarSistema.implement;

import java.util.List;

import bo.gob.presidencia.registrarSistema.dao.IRolDao;
import bo.gob.presidencia.registrarSistema.entities.Rol;
import bo.gob.presidencia.registrarSistema.services.IRolService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class RolServiceImpl implements IRolService {

   @Autowired
    private IRolDao rolDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<Rol> findAll(){
        return (List<Rol>) rolDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Rol findById(final Long id) {
        return rolDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public Rol save(final Rol rol) {
        return rolDao.save(rol);
    }

    @Override
    @Transactional
    public void delete(final Long id) {
        rolDao.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Rol> findByRol(final String rol) {
        return (List<Rol>) rolDao.findByRol(rol);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Rol> rolSinAsignar(Long idpermiso, Long idsistema){
        return (List<Rol>) rolDao.rolSinAsignar(idpermiso, idsistema);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Rol> rolAsignados(Long idpermiso, Long idsistema){
        return (List<Rol>) rolDao.rolAsignados(idpermiso, idsistema);
    }
}