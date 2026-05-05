package co.edu.usco.pw.consultas_medicas.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
@Configuration
public class SwaggerConfig {

	 @Bean
	    public OpenAPI customOpenAPI() {
	        return new OpenAPI()
	                .info(new Info()
	                        .title("API Parqueadero")
	                        .version("1.0.0")
	                        .description("API para la gestión de entradas y salidas de vehículos en un parqueadero.")
	        				.termsOfService("http://algo.com/terminos")
	        				.contact(new io.swagger.v3.oas.models.info.Contact().name("Oscar Cerquera")
	        				 .email("u20242227701@usco.edu.co")));
	    }
}
