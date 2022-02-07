package bo.gob.bja.ssoserver.services;

import java.util.List;

import bo.gob.bja.ssoserver.entities.Usuario;

public interface IUsuarioService {
    
    public Usuario findByUsuario(String usuario);

    public List<Usuario> findAll();

    public Usuario findById(Long id);

    public Usuario save(Usuario usuario);

    public void delete(Long id);
}