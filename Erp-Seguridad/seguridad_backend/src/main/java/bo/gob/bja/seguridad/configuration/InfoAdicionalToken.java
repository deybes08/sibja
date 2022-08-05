package bo.gob.bja.seguridad.configuration;

import java.util.HashMap;
import java.util.Map;

import bo.gob.bja.seguridad.entities.Usuario;
import bo.gob.bja.seguridad.services.IUsuarioService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.oauth2.common.DefaultOAuth2AccessToken;
import org.springframework.security.oauth2.common.OAuth2AccessToken;
import org.springframework.security.oauth2.provider.OAuth2Authentication;
import org.springframework.security.oauth2.provider.token.TokenEnhancer;
import org.springframework.stereotype.Component;

@Component
public class InfoAdicionalToken implements TokenEnhancer {
    
    @Autowired
    private IUsuarioService usuarioService;

    @Override
    public OAuth2AccessToken enhance(OAuth2AccessToken accessToken, OAuth2Authentication authentication){
       Usuario usuario = usuarioService.findByUsuario(authentication.getName());

       String apellidos = "";

       if(usuario.getPersona().getSegundoApellido() == null) {
        apellidos = usuario.getPersona().getPrimerApellido();
       } else {
        apellidos = usuario.getPersona().getPrimerApellido() + " " + usuario.getPersona().getSegundoApellido();
       }

       Map<String, Object> info = new HashMap<>();
       info.put("Nombres", usuario.getPersona().getNombres());
       info.put("Apellido", apellidos);
       info.put("Email", usuario.getPersona().getCorreoElectronico());
       info.put("idu", usuario.getIdusuario());
       info.put("idp", usuario.getPersona().getIdpersona());   
       info.put("foto", usuario.getPersona().getFoto()); 
       ((DefaultOAuth2AccessToken) accessToken).setAdditionalInformation(info);
       return accessToken;
    }
}