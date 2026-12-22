package br.com.fiapx.auth.application;

import br.com.fiapx.auth.domain.Usuario;

import java.util.Optional;

public interface UsuarioRepository {
    boolean existePorEmail(String email);

    Optional<Usuario> buscarPorEmail(String email);

    Usuario salvar(Usuario usuario);
}
