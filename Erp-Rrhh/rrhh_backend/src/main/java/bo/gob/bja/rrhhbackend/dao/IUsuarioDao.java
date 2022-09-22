package bo.gob.bja.rrhhbackend.dao;

import bo.gob.bja.rrhhbackend.entities.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface IUsuarioDao extends JpaRepository<Usuario, Long> {

    @Query(value = "select * from seguridad.usuario where usuario = ?1 limit 1", nativeQuery = true)
    public Usuario findByUsuario(String usuario);
}
