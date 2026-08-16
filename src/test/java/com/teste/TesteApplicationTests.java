package com.teste;

import com.teste.model.Usuario;
import com.teste.repository.UsuarioRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
class TesteApplicationTests {

	@Autowired
	private UsuarioRepository usuarioRepository;

	@Autowired
	private PasswordEncoder passwordEncoder;

	@Test
	void contextLoads() {
	}

	@Test
	void deveCriarUsuarioAdminPadrao() {
		Usuario usuario = usuarioRepository.findByUsername("admin").orElse(null);
		assertTrue(usuario != null, "Usuário admin deve existir por padrão");
		assertTrue(passwordEncoder.matches("admin", usuario.getPassword()), "Senha padrão do admin deve ser admin");
	}

}
