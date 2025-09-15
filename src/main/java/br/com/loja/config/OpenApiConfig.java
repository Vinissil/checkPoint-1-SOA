package br.com.loja.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(info = @Info(title = "Loja Online", version = "1.0.0", description = "CRUD de Clientes e Produtos"))
public class OpenApiConfig {}
