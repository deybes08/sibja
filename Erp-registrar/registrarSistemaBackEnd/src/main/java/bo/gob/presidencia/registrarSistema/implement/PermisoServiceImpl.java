package bo.gob.presidencia.registrarSistema.implement;

import java.util.List;

import bo.gob.presidencia.registrarSistema.dao.IPermisoDao;
import bo.gob.presidencia.registrarSistema.entities.Permiso;
import bo.gob.presidencia.registrarSistema.services.IPermisoService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PermisoServiceImpl  implements IPermisoService{

    @Autowired
    private IPermisoDao permisoDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<Permiso> findAll(){
        return (List<Permiso>) permisoDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Permiso findById(Long id) {
        return permisoDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public Permiso save(Permiso Permiso) {
        return permisoDao.save(Permiso);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        permisoDao.deleteById(id);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Permiso> permisoSinAsignar(Long idusuario) {
        return (List<Permiso>) permisoDao.permisoSinAsignar(idusuario);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Permiso> permisoAsignados(Long idusuario) {
        return (List<Permiso>) permisoDao.permisoAsignados(idusuario);
    }
}