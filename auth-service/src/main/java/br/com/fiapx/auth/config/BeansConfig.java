package br.com.fiapx.auth.config;

import br.com.fiapx.auth.application.AutenticarUsuarioUseCase;
import br.com.fiapx.auth.application.CadastrarUsuarioUseCase;
import br.com.fiapx.auth.application.GeradorToken;
import br.com.fiapx.auth.application.CodificadorSenha;
import br.com.fiapx.auth.application.UsuarioRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Configuration
public class BeansConfig {

    @Bean
    CodificadorSenha codificadorSenha() {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        return new CodificadorSenha() {
            @Override
            public String codificar(String senha) {
                return encoder.encode(senha);
            }

            @Override
            public boolean confere(String senha, String hash) {
                return encoder.matches(senha, hash);
            }
        };
    }

    @Bean
    AutenticarUsuarioUseCase autenticarUsuarioUseCase(UsuarioRepository repository, CodificadorSenha codificador,
                                                      GeradorToken gerador) {
        return new AutenticarUsuarioUseCase(repository, codificador, gerador);
    }

    @Bean
    CadastrarUsuarioUseCase cadastrarUsuarioUseCase(UsuarioRepository repository, CodificadorSenha codificador) {
        return new CadastrarUsuarioUseCase(repository, codificador);
    }
}
