package bo.gob.bja.ssoserver.dao;

import bo.gob.bja.ssoserver.entities.Usuario;

import org.springframework.data.repository.CrudRepository;

public interface IUsuarioDao extends CrudRepository<Usuario, Long> {
    
    public Usuario findByUsuario(String usuario);
}