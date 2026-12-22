package br.com.fiapx.auth.application;

import br.com.fiapx.auth.domain.CredenciaisInvalidasException;

import java.util.Locale;

public class AutenticarUsuarioUseCase {

    private final UsuarioRepository repository;
    private final CodificadorSenha codificador;
    private final GeradorToken gerador;

    public AutenticarUsuarioUseCase(UsuarioRepository repository, CodificadorSenha codificador, GeradorToken gerador) {
        this.repository = repository;
        this.codificador = codificador;
        this.gerador = gerador;
    }

    public String executar(String email, String senha) {
        return repository.buscarPorEmail(email.trim().toLowerCase(Locale.ROOT))
                .filter(usuario -> codificador.confere(senha, usuario.senhaHash()))
                .map(gerador::gerar)
                .orElseThrow(CredenciaisInvalidasException::new);
    }
}
