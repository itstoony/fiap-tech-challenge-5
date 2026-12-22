package br.com.fiapx.auth.application;

import br.com.fiapx.auth.domain.EmailJaCadastradoException;
import br.com.fiapx.auth.domain.Usuario;

import java.util.Locale;
import java.util.UUID;

public class CadastrarUsuarioUseCase {

    private final UsuarioRepository repository;
    private final CodificadorSenha codificador;

    public CadastrarUsuarioUseCase(UsuarioRepository repository, CodificadorSenha codificador) {
        this.repository = repository;
        this.codificador = codificador;
    }

    public Usuario executar(String nome, String email, String senha) {
        String emailNormalizado = email.trim().toLowerCase(Locale.ROOT);
        if (repository.existePorEmail(emailNormalizado)) {
            throw new EmailJaCadastradoException();
        }
        Usuario usuario = new Usuario(UUID.randomUUID(), nome.trim(), emailNormalizado, codificador.codificar(senha));
        return repository.salvar(usuario);
    }
}
