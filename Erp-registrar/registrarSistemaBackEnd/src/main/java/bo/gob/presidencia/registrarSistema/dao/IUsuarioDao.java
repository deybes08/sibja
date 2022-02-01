package bo.gob.presidencia.registrarSistema.dao;

import bo.gob.presidencia.registrarSistema.entities.Usuario;

import org.springframework.data.repository.CrudRepository;

public interface IUsuarioDao extends CrudRepository<Usuario, Long> {
    
    public Usuario findByUsuario(String usuario);
}