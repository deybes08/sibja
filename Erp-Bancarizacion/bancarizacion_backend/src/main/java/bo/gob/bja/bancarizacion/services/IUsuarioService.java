package bo.gob.bja.bancarizacion.services;

import bo.gob.bja.bancarizacion.entities.Usuario;

public interface IUsuarioService {

    public Usuario findByUsuario(String usuario);
}
