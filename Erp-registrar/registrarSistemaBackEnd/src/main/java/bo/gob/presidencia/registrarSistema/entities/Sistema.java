package bo.gob.presidencia.registrarSistema.entities;

import bo.gob.presidencia.registrarSistema.configuration.JwtConfig;
import java.io.Serializable;
import java.util.List;
import java.util.UUID;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.PrePersist;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.time.LocalDate;
import javax.persistence.Column;
import javax.persistence.PreUpdate;
import javax.servlet.http.HttpServletRequest;

import lombok.Data;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

@Entity
@Table(name ="sistema", schema = "seguridad")
@Data
public class Sistema implements Serializable{
    
    private static final long serialVersionUID = 1L;

   @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idsistema;
    @Column(unique = true)
    private String nombre;
    private String descripcion;
    private String icono;
    private Boolean activo;
    
    private LocalDate fecharegistro;
    /* datos del client oauth2 */
    @Column(name = "client_id", unique = true) 
    private String clientId;
    @Column(name = "client_secret" , unique = true)  
    private String clientSecret;
    @Column(name = "resource_ids")  
    private String resourceIds;
    @Column(name = "secret_required") 
    private boolean secretRequired;
    private boolean scoped;
    private String scope;
    @Column(name = "authorized_grant_types") 
    private String authorizedGrantTypes;
    @Column(name = "registered_redirect_uri")  
    private String registeredRedirectUri;
    private String authorities;
    @Column(name = "access_token_validity_seconds") 
    private Integer accessTokenValiditySeconds;
    @Column(name = "refresh_token_validity_seconds") 
    private Integer refreshTokenValiditySeconds;
    @Column(name = "auto_approve")  
    private boolean autoApprove;
    @Column(unique = true)
    private String sigla;
    private String ipCreacion;
    private String creadoPor;

    @JsonIgnoreProperties(value = {"hibernateLazyInitializer", "handler"})    
    @OneToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    @JoinColumn(name = "idsistema")
    private List<Rol> rols;
    
    @PrePersist
    public void prePersist() {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.currentRequestAttributes())
           .getRequest();
        fecharegistro = LocalDate.now();
        ipCreacion = request.getRemoteAddr();
        creadoPor =request.getUserPrincipal().getName();
        clientId = UUID.randomUUID().toString().concat(sigla);
        clientSecret = UUID.randomUUID().toString();
        accessTokenValiditySeconds = JwtConfig.access_token_validity;
        refreshTokenValiditySeconds = JwtConfig.refresh_token_validity;
        authorities = JwtConfig.authorities;
        authorizedGrantTypes = JwtConfig.authorized_GrantTypes;
        autoApprove = JwtConfig.auto_Approve;
        resourceIds = JwtConfig.resource_Ids;
        scope = JwtConfig.scope;
        scoped = JwtConfig.scoped;
        secretRequired = JwtConfig.secret_Required;
     
    }
    
    @PreUpdate
    public void preUpdate() {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.currentRequestAttributes())
           .getRequest();
        fecharegistro = LocalDate.now();
        ipCreacion = request.getRemoteHost();
        creadoPor =request.getUserPrincipal().getName();
        clientId = UUID.randomUUID().toString().concat(sigla);
        clientSecret = UUID.randomUUID().toString();
        accessTokenValiditySeconds = JwtConfig.access_token_validity;
        refreshTokenValiditySeconds = JwtConfig.refresh_token_validity;
        authorities = JwtConfig.authorities;
        authorizedGrantTypes = JwtConfig.authorized_GrantTypes;
        autoApprove = JwtConfig.auto_Approve;
        resourceIds = JwtConfig.resource_Ids;
        scope = JwtConfig.scope;
        scoped = JwtConfig.scoped;
        secretRequired = JwtConfig.secret_Required;
     
    }
    

}