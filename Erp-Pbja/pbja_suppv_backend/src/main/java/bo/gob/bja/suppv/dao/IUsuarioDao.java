package bo.gob.bja.suppv.dao;

import bo.gob.bja.suppv.entities.Usuario;
import org.springframework.data.repository.CrudRepository;

public interface IUsuarioDao extends CrudRepository<Usuario, Long> {

    public Usuario findByUsuario(String usuario);
}
