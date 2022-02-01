package bo.gob.presidencia.ssoserver.implement;

import java.util.ArrayList;
import java.util.List;

import bo.gob.presidencia.ssoserver.dao.IUsuarioDao;
import bo.gob.presidencia.ssoserver.entities.Permiso;
import bo.gob.presidencia.ssoserver.entities.Rol;
import bo.gob.presidencia.ssoserver.entities.Usuario;
import bo.gob.presidencia.ssoserver.services.IUsuarioService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UsuarioServiceImpl implements IUsuarioService, UserDetailsService {

    private Logger logger = LoggerFactory.getLogger(UsuarioServiceImpl.class);

    @Autowired
    private IUsuarioDao usuarioDao;

    @Override
    @Transactional(readOnly = true)
    public UserDetails loadUserByUsername(String nombreusuario) throws UsernameNotFoundException {
        
        Usuario usuario = usuarioDao.findByUsuario(nombreusuario);

        if(usuario == null){
            logger.error("Error en el login: no existe el usuario '"+nombreusuario+"'en el sistema!");
            throw new UsernameNotFoundException("Error en el login: no existe el usuario '"+nombreusuario+"'en el sistema!");
        }else{
            List<GrantedAuthority> authorities= new ArrayList<>();
        
            for (Permiso permiso : usuario.getPermisos()) {
                logger.info("Permiso: " + permiso.getNombre());
                for (Rol rol : permiso.getRols()) {
                    authorities.add(new SimpleGrantedAuthority(rol.getRol()));
                    logger.info("Rol: " + rol.getRol());
                }
            }
            return new User(usuario.getUsuario(), usuario.getClave(),usuario.getActivo(),true,true,true,authorities);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public Usuario findByUsuario(String usuario) {
        return usuarioDao.findByUsuario(usuario);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Usuario> findAll() {
        return (List<Usuario>) usuarioDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Usuario findById(Long id) {
        return usuarioDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public Usuario save(Usuario usuario) {
        return usuarioDao.save(usuario);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        usuarioDao.deleteById(id);
    }

}