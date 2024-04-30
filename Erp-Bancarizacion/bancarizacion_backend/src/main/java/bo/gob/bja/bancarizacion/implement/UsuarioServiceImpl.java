package bo.gob.bja.bancarizacion.implement;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import bo.gob.bja.bancarizacion.dao.IUsuarioDao;
import bo.gob.bja.bancarizacion.entities.Usuario;
import bo.gob.bja.bancarizacion.services.IUsuarioService;

@Service
public class UsuarioServiceImpl implements IUsuarioService {

    @Autowired
    private IUsuarioDao usuarioDao;

    @Override
    public Usuario findByUsuario(String usuario) {
        return usuarioDao.findByUsuario(usuario);
    }
}
