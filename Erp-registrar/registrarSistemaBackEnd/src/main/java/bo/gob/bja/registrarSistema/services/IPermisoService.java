package bo.gob.presidencia.registrarSistema.services;

import java.util.List;

import bo.gob.presidencia.registrarSistema.entities.Permiso;

public interface IPermisoService {

    public List<Permiso> findAll();

    public Permiso findById(Long id);

    public Permiso save(Permiso menu);

    public void delete(Long id);
    
    public List<Permiso> permisoSinAsignar(Long idusuario);

    public List<Permiso> permisoAsignados(Long idusuario);
    
}