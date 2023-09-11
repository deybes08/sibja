package bo.gob.bja.rrhhbackend.configuration;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.Ordered;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.oauth2.config.annotation.web.configuration.ResourceServerConfigurerAdapter;
import org.springframework.security.oauth2.provider.token.RemoteTokenServices;
import org.springframework.security.oauth2.provider.token.ResourceServerTokenServices;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

@Configuration
public class ResourceServerConfig extends ResourceServerConfigurerAdapter {

	@Autowired
	private Environment environment;
    
    @Override
    public void configure(HttpSecurity http) throws Exception{
        http.authorizeRequests()
        .antMatchers(HttpMethod.GET, "/api/upload/mostrarimagen/*", "/image/**", "/api/uploads/img/**", "/api/uploads/archivos/**", "/api/titulo/uploads/**", "/api/curso/uploads/**", "/api/experiencia-laboral/uploads/**", "/api/memorandum/uploads/**", "/api/condicionlaboral/uploads/**").permitAll()
        .antMatchers(HttpMethod.POST, "/api/empleados/**").permitAll()  
        .anyRequest().authenticated() 
        .and().cors().configurationSource(corsConfigurationSource());
    } 

    @Bean
    public CorsConfigurationSource corsConfigurationSource(){
        CorsConfiguration configuration = new CorsConfiguration();

        configuration.setAllowedOrigins(Arrays.asList("*"));
        configuration.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        configuration.setAllowCredentials(true);
        configuration.setAllowedHeaders(Arrays.asList("Content-type", "Authorization"));
    
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }
    
    @Bean
    public FilterRegistrationBean<CorsFilter> corsFilter(){
        FilterRegistrationBean<CorsFilter> bean = new FilterRegistrationBean<CorsFilter>(new CorsFilter(corsConfigurationSource()));
        bean.setOrder(Ordered.HIGHEST_PRECEDENCE);
        return bean;
    }

    @Bean
    public ResourceServerTokenServices tokenService(){
        RemoteTokenServices tokenServices = new RemoteTokenServices();
        tokenServices.setClientId("ssoadmin");
        tokenServices.setClientSecret("n48oS94CbEt5cLdzjK3Bv52K");
        
        String[] profiles = environment.getActiveProfiles();
        String endpoint="";
        
        switch (profiles[0]) {
			case "dev":
		        endpoint="http://localhost:8780/app-seguridad/oauth/check_token";
			break;
			case "test":
		        endpoint="http://test.bja.gob.bo:8780/app-seguridad/oauth/check_token";
			break;
			case "pre":
		        endpoint="http://desarrollo.bja.gob.bo:8780/app-seguridad/oauth/check_token";
			break;
			case "prod":
		        endpoint="https://sibja.bja.gob.bo:8780/app-seguridad/oauth/check_token";
			break;
		}    
        tokenServices.setCheckTokenEndpointUrl(endpoint);
        return tokenServices;        
    }

}