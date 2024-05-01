package bo.gob.bja.bancarizacion.dao;

import org.springframework.data.repository.CrudRepository;

import bo.gob.bja.bancarizacion.entities.Usuario;

public interface IUsuarioDao extends CrudRepository<Usuario, Long> {

    public Usuario findByUsuario(String usuario);
}
