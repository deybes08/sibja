package bo.gob.presidencia.ssoserver.dao;

import bo.gob.presidencia.ssoserver.entities.Usuario;

import org.springframework.data.repository.CrudRepository;

public interface IUsuarioDao extends CrudRepository<Usuario, Long> {
    
    public Usuario findByUsuario(String usuario);
}