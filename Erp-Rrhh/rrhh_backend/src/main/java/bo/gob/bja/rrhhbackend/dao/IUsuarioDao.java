package bo.gob.bja.rrhhbackend.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.rrhhbackend.entities.Usuario;

public interface IUsuarioDao extends JpaRepository<Usuario, Long>{
    
    public Usuario findByUsuario(String usuario);
}
