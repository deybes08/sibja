package bo.gob.bja.rrhhbackend.implement;

import bo.gob.bja.rrhhbackend.dao.IUsuarioDao;
import bo.gob.bja.rrhhbackend.entities.Usuario;
import bo.gob.bja.rrhhbackend.services.IUsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UsuarioServiceImpl implements IUsuarioService {

    @Autowired
    private IUsuarioDao usuarioDao;

    @Override
    @Transactional(readOnly = true)
    public Usuario findByUsuario(String usuario) {
        return usuarioDao.findByUsuario(usuario);
    }
}
