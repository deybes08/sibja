package bo.gob.presidencia.registrarSistema.services;

import java.util.List;

import bo.gob.presidencia.registrarSistema.entities.Rol;

public interface IRolService {

    public List<Rol> findAll();

    public Rol findById(Long id);

    public Rol save(Rol rol);

    public void delete(Long id);

    public List<Rol> findByRol(String rol);

    public List<Rol> rolSinAsignar(Long idpermiso, Long idsistema);

    public List<Rol> rolAsignados(Long idpermiso, Long idsistema);
}