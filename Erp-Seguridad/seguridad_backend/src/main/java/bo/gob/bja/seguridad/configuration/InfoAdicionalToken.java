package bo.gob.bja.seguridad.configuration;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.oauth2.common.DefaultOAuth2AccessToken;
import org.springframework.security.oauth2.common.OAuth2AccessToken;
import org.springframework.security.oauth2.provider.OAuth2Authentication;
import org.springframework.security.oauth2.provider.token.TokenEnhancer;
import org.springframework.stereotype.Component;

import bo.gob.bja.seguridad.entities.Usuario;
import bo.gob.bja.seguridad.services.IUsuarioService;

@Component
public class InfoAdicionalToken implements TokenEnhancer {
    
    @Autowired
    private IUsuarioService usuarioService;

    @Override
    public OAuth2AccessToken enhance(OAuth2AccessToken accessToken, OAuth2Authentication authentication){
       Usuario usuario = usuarioService.findByUsuario(authentication.getName());

 
       Map<String, Object> info = new HashMap<>();
       info.put("Usuario", usuario.getUsuario());
       info.put("Nombres", usuario.getPersona().getNombres());
       info.put("PrimerApellido", usuario.getPersona().getPrimerApellido());
       info.put("SegundoApellido", usuario.getPersona().getSegundoApellido());
       info.put("Email", usuario.getPersona().getCorreoElectronico());
       info.put("idu", usuario.getIdusuario());
       info.put("idp", usuario.getPersona().getIdpersona());   
       info.put("foto", usuario.getPersona().getFoto()); 
       ((DefaultOAuth2AccessToken) accessToken).setAdditionalInformation(info);
<<<<<<< Updated upstream
<<<<<<< Updated upstream
<<<<<<< Updated upstream
       ((DefaultOAuth2AccessToken) accessToken).setExpiration(new Date(1699713819000L));
=======
       ((DefaultOAuth2AccessToken) accessToken).setExpiration(new Date(1703538718000L));
>>>>>>> Stashed changes
=======
       ((DefaultOAuth2AccessToken) accessToken).setExpiration(new Date(1703538718000L));
>>>>>>> Stashed changes
=======
       ((DefaultOAuth2AccessToken) accessToken).setExpiration(new Date(1703538718000L));
>>>>>>> Stashed changes
       return accessToken;
    }
}