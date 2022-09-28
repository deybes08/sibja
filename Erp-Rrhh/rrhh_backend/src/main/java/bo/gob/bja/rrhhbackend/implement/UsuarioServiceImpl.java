package bo.gob.bja.rrhhbackend.implement;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import bo.gob.bja.rrhhbackend.dao.IUsuarioDao;
import bo.gob.bja.rrhhbackend.entities.Usuario;
import bo.gob.bja.rrhhbackend.services.IUsuarioService;

@Service
public class UsuarioServiceImpl implements IUsuarioService{
    
    @Autowired
    private IUsuarioDao usuarioDao;
    
    @Override
    public Usuario findByUsuario(String usuario) {
        return usuarioDao.findByUsuario(usuario);
    }
}
