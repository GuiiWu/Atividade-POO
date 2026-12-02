package br.com.biblioteca.apilivros;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class ApiLivrosApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext contexto = SpringApplication.run(ApiLivrosApplication.class, args);
		String porta = contexto.getEnvironment().getProperty("local.server.port");
		System.out.println();
		System.out.println("API rodando em: http://localhost:" + porta + "/livros");
		System.out.println();
	}

}
