package com.noriolt.api.config.swagger;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI noriOltOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("NoriOLT API")
                        .description("""
                                API para gerenciamento de OLTs multi-fabricantes.
                                
                                Suporta:
                                • Huawei
                                • ZTE
                                • Nokia
                                • VSOL
                                • Furukawa
                                • FiberHome
                                • Datacom
                                • Dasan
                                
                                Arquitetura baseada em adapters por fabricante.                               
                                """)        
                        .version("v1.0.0")
                        .contact(new Contact()
                                .name("NoriOLT Team")
                                .email("suporte@noriolt.com")
                                .url("https://noriolt.com"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("https://www.apache.org/licenses/LICENSE-2.0.html")));
    }
}
