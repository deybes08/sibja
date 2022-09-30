package bo.gob.bja.rrhhbackend.services;

import bo.gob.bja.rrhhbackend.entities.Usuario;

public interface IUsuarioService {
    
    public Usuario findByUsuario(String usuario);
}
