package com.appoint.adapters.config

import io.swagger.v3.oas.models.OpenAPI
import io.swagger.v3.oas.models.info.Contact
import io.swagger.v3.oas.models.info.Info
import io.swagger.v3.oas.models.info.License
import io.swagger.v3.oas.models.security.SecurityScheme
import io.swagger.v3.oas.models.servers.Server
import io.swagger.v3.oas.models.tags.Tag
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class OpenApiConfig {

    @Bean
    fun customOpenAPI(): OpenAPI {
        return OpenAPI()
            .info(
                Info()
                    .title("Appoint API")
                    .version("1.0")
                    .description("API do aplicativo Appoint, que envia mensagens de confirmação de atendimento.")
                    .termsOfService("https://appoint.com/terms")  // Termos de uso
                    .contact(
                        Contact()
                            .name("Equipe de Desenvolvimento Appoint")
                            .email("contato@appoint.com")
                            .url("https://github.com/equipe-appoint")
                    )
                    .license(
                        License()
                            .name("Licença MIT")
                            .url("https://opensource.org/licenses/MIT")
                    )
            )
            .servers(
                listOf(
                    Server().url("http://localhost:8080").description("Localhost"),
                    Server().url("http://34.29.1.1").description("GKE Service"),
                    Server().url("appoint-gke").description("Nome service do GKE")
                )
            )
            .addTagsItem(Tag().name("Usuário").description("Operações relacionadas aos usuários do sistema"))
            .components(
                io.swagger.v3.oas.models.Components().apply {
                    addSecuritySchemes(
                        "bearerAuth",
                        SecurityScheme()
                            .type(SecurityScheme.Type.HTTP)
                            .scheme("bearer")
                            .bearerFormat("JWT")
                            .description("JWT usado para autenticação")
                    )
                }
            )
    }
}