package bo.gob.presidencia.ssoserver.implement;

import java.util.List;

import bo.gob.presidencia.ssoserver.dao.ISistemaDao;
import bo.gob.presidencia.ssoserver.entities.Sistema;
import bo.gob.presidencia.ssoserver.services.ISistemaService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.oauth2.provider.ClientDetails;
import org.springframework.security.oauth2.provider.ClientDetailsService;
import org.springframework.security.oauth2.provider.ClientRegistrationException;
import org.springframework.security.oauth2.provider.client.BaseClientDetails;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SistemaServiceImpl implements ISistemaService, ClientDetailsService {
    
    @Autowired
    private ISistemaDao sistemaDao;
    
    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @Override
    @Transactional(readOnly = true)
    public List<Sistema> findAll() {
        return (List<Sistema>) sistemaDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Sistema findById(Long id) {
        return sistemaDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public Sistema save(Sistema sistema) {
        return sistemaDao.save(sistema);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        sistemaDao.deleteById(id);
    }
    
    
    @Override
    @Transactional(readOnly = true)
    public ClientDetails loadClientByClientId(String cliente) throws ClientRegistrationException {
        Sistema sistema = sistemaDao.findBySigla(cliente);

        String resourceIds = sistema.getResourceIds();
        String scopes = sistema.getScope();
        String grantTypes = sistema.getAuthorizedGrantTypes();
        String authorities = sistema.getAuthorities();

        BaseClientDetails base = new BaseClientDetails(sistema.getClientId(), resourceIds, scopes, grantTypes, authorities);
        base.setClientSecret(passwordEncoder.encode(sistema.getClientSecret()));
        base.setAccessTokenValiditySeconds(sistema.getAccessTokenValiditySeconds());
        base.setRefreshTokenValiditySeconds(sistema.getRefreshTokenValiditySeconds());
        //ase.setAutoApproveScopes();
        return base;
    }

    @Override
    @Transactional(readOnly = true)
    public Sistema findByClienteid(String cliente) {
        return sistemaDao.findByClientId(cliente);
    }

    @Override
    @Transactional(readOnly = true)
    public Sistema findBySigla(String sigla) {
        return sistemaDao.findBySigla(sigla);
    }
    
}