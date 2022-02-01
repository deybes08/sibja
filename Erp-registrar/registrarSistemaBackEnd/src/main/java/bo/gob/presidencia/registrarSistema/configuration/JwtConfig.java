package bo.gob.presidencia.registrarSistema.configuration;

public class JwtConfig {
    public static final Integer access_token_validity = 3600;
    public static final Integer refresh_token_validity = 3600;
    public static final String authorities = " ";
    public static final String authorized_GrantTypes = "password,refresh_token";
    public static final Boolean auto_Approve = true;
    public static final String resource_Ids = "oauth2-resource";
    public static final String scope = "read,write";
    public static final Boolean scoped = false;
    public static final Boolean secret_Required = true;
}
    