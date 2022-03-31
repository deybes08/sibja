package bo.gob.bja.seguridad.dao;

import org.springframework.data.repository.CrudRepository;

import bo.gob.bja.seguridad.entities.Usuario;

public interface IUsuarioDao extends CrudRepository<Usuario, Long> {
    
    public Usuario findByUsuario(String usuario);
}