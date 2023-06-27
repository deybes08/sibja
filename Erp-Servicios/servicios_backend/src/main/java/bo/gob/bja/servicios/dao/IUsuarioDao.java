package bo.gob.bja.servicios.dao;

import org.springframework.data.repository.CrudRepository;

import bo.gob.bja.servicios.entities.Usuario;

public interface IUsuarioDao extends CrudRepository<Usuario, Long> {
    
    public Usuario findByUsuario(String usuario);
}