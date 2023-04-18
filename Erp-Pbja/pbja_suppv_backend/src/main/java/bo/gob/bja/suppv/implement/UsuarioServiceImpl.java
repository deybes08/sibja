package bo.gob.bja.suppv.implement;

import bo.gob.bja.suppv.dao.IUsuarioDao;
import bo.gob.bja.suppv.entities.Usuario;
import bo.gob.bja.suppv.services.IUsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UsuarioServiceImpl implements IUsuarioService {

    @Autowired
    private IUsuarioDao usuarioDao;

    @Override
    public Usuario findByUsuario(String usuario) {
        return usuarioDao.findByUsuario(usuario);
    }
}
