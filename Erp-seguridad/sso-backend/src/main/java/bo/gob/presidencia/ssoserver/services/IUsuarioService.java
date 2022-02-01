package bo.gob.presidencia.ssoserver.services;

import java.util.List;

import bo.gob.presidencia.ssoserver.entities.Usuario;

public interface IUsuarioService {
    
    public Usuario findByUsuario(String usuario);

    public List<Usuario> findAll();

    public Usuario findById(Long id);

    public Usuario save(Usuario usuario);

    public void delete(Long id);
}