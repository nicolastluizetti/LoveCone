package com.teste;

import com.teste.model.Doce;
import com.teste.model.Usuario;
import com.teste.repository.DoceRepository;
import com.teste.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.ArrayList;
import java.util.List;

@SpringBootApplication
public class TesteApplication {

	public static void main(String[] args) {
		SpringApplication.run(TesteApplication.class, args);
	}

	@Bean
	public CommandLineRunner demo(DoceRepository repository, UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
		return (args) -> {
			if (repository.count() == 0) {
				Doce doce1 = new Doce(
					null,
					"Oreo Surprise",
					15.00,
					18.00,
					"/imagem/oreosurprise.jpeg",
					"Uma explosão de textura crocante com creme suave e um toque irresistível de Oreo.",
					new ArrayList<>()
				);
				Doce doce2 = new Doce(
					null,
					"Brownie",
					15.00,
					18.00,
					"/imagem/brownie.jpeg",
					"Brownie delicioso com camadas de chocolate e recheio cremoso.",
					new ArrayList<>()
				);
				Doce doce3 = new Doce(
					null,
					"Cápsula Artesanal de Café",
					15.00,
					18.00,
					"/imagem/capsula-de-cafe.png",
					"Uma experiência gourmet para quem ama café com personalidade, aroma e sabor marcantes.",
					new ArrayList<>()
				);

				repository.saveAll(List.of(doce1, doce2, doce3));
			}

			if (usuarioRepository.findByUsername("admin").isEmpty()) {
				Usuario admin = Usuario.builder()
						.username("admin")
						.password(passwordEncoder.encode("fla09raf"))
						.email("admin@lovecore.com")
						.roles(List.of("ADMIN"))
						.build();
				usuarioRepository.save(admin);
			}
		};
	}

}
