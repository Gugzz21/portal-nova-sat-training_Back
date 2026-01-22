package com.gate.api_portal_nova_sat_trainning;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.boot.CommandLineRunner;
import com.gate.api_portal_nova_sat_trainning.repository.UsuarioRepository;
import com.gate.api_portal_nova_sat_trainning.config.SecurityConfiguration;
import com.gate.api_portal_nova_sat_trainning.entity.Usuario;
import com.gate.api_portal_nova_sat_trainning.entity.UsuarioRole;

@SpringBootApplication
public class ApiPortalNovaSatTrainningApplication {

	public static void main(String[] args) {
		SpringApplication.run(ApiPortalNovaSatTrainningApplication.class, args);
	}

	@Bean
	public OpenAPI customOpenAPI() {
		return new OpenAPI()
				.info(new Info().title("API Portal Nova SAT Training").version("1.0.0"))
				.addSecurityItem(new SecurityRequirement().addList("bearerAuth"))
				.components(new Components()
						.addSecuritySchemes("bearerAuth",
								new SecurityScheme()
										.type(SecurityScheme.Type.HTTP)
										.scheme("bearer")
										.bearerFormat("JWT")));
	}

	@Bean
	public CommandLineRunner createDefaultAdmin(UsuarioRepository usuarioRepository, SecurityConfiguration securityConfiguration) {
		return args -> {
			String adminEmail = "admin@admin.com";
			if (usuarioRepository.findByEmail(adminEmail).isEmpty()) {
				Usuario admin = new Usuario();
				admin.setNome("admin");
				admin.setEmail(adminEmail);
				admin.setSenha(securityConfiguration.passwordEncoder().encode("admin123"));
				admin.setRole(UsuarioRole.ADMIN);
				usuarioRepository.save(admin);
			}
		};
	}

}
