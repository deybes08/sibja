package bo.gob.bja.servicios.configuration;

import com.google.common.collect.Lists;
import java.util.Collections;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import springfox.documentation.builders.PathSelectors;
import springfox.documentation.builders.RequestHandlerSelectors;
import springfox.documentation.service.ApiInfo;
import springfox.documentation.service.ApiKey;
import springfox.documentation.spi.DocumentationType;
import springfox.documentation.spring.web.plugins.Docket;
import springfox.documentation.swagger2.annotations.EnableSwagger2;

@Configuration
@EnableSwagger2
public class SwaggerConfig {

    @Bean
    public Docket apiDocket() {
        return new Docket(DocumentationType.SWAGGER_2)
                .select()
                .apis(RequestHandlerSelectors.basePackage("bo.gob.bja.servicios.controllers"))
                .paths(PathSelectors.any())
                .build()
                .apiInfo(getApiInfo())
                //.securityContexts(Lists.newArrayList(securityContext()))
                .securitySchemes(Lists.newArrayList(apiKey()));
    }

    private ApiInfo getApiInfo() {
        return new ApiInfo(
                "BJA Suppv Servicios API",
                "Servicios API Subsidio Universal Prenatal Por la Vida (SUPPV)",
                "1.0",
                "",
                null,
                "",
                "",
                Collections.emptyList()
        );
    }

    private ApiKey apiKey() {
        return new ApiKey("token", "Authorization", "header");
    }

}
