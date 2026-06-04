package ua.opnu.labwork2.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(
                        new Info()
                                .title("REST API системи керування онлайн-курсами")
                                .version("1.0.0")
                                .description("""
                                        REST API для управління курсами, студентами, викладачами,
                                        модулями та записами на курси.
                                        Забезпечує повний CRUD для сутностей, валідацію даних
                                        та обробку виключень.
                                        Використовує Spring Boot, Spring Data JPA та PostgreSQL.
                                        """)
                                .contact(
                                        new Contact()
                                                .name("Кафедра комп'ютерних систем ІКС")
                                                .email("support@opnu.ua")
                                                .url("https://op.edu.ua")
                                )
                                .license(new License()
                                        .name("Apache 2.0")
                                        .url("https://springdoc.org"))
                );
    }
}
