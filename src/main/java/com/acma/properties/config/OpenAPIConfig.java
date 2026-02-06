package com.acma.properties.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(info=@Info(title="Acma Users Management Service"
        ,description = "Acma Users Management Services"
        ,version = "V1",license = @License(name = "TechHubVault",url = "www.techhubvault.com",identifier = "copyright@2024")
        ,contact = @Contact(name="rachana",url = "",email="rachana@gmail.com")))
@SecurityScheme(name = "bearerAuth",scheme = "bearer ",type = SecuritySchemeType.HTTP,bearerFormat = "JWT")
public class OpenAPIConfig {

}

