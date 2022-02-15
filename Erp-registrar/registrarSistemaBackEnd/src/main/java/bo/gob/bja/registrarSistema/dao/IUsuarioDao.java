package bo.gob.bja.registrarSistema.dao;

import bo.gob.bja.registrarSistema.entities.Usuario;

import org.springframework.data.repository.CrudRepository;

public interface IUsuarioDao extends CrudRepository<Usuario, Long> {
    
    public Usuario findByUsuario(String usuario);
}