package bo.gob.bja.suppv.services;

import bo.gob.bja.suppv.entities.Usuario;

public interface IUsuarioService {

    public Usuario findByUsuario(String usuario);
}
