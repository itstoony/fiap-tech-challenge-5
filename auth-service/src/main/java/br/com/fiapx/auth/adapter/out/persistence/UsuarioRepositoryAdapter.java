package br.com.fiapx.auth.adapter.out.persistence;

import br.com.fiapx.auth.application.UsuarioRepository;
import br.com.fiapx.auth.domain.EmailJaCadastradoException;
import br.com.fiapx.auth.domain.Usuario;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
class UsuarioRepositoryAdapter implements UsuarioRepository {

    private final UsuarioJpaRepository jpa;

    UsuarioRepositoryAdapter(UsuarioJpaRepository jpa) {
        this.jpa = jpa;
    }

    @Override
    public boolean existePorEmail(String email) {
        return jpa.existsByEmail(email);
    }

    @Override
    public Optional<Usuario> buscarPorEmail(String email) {
        return jpa.findByEmail(email).map(UsuarioEntity::paraDominio);
    }

    @Override
    public Usuario salvar(Usuario usuario) {
        try {
            jpa.saveAndFlush(new UsuarioEntity(usuario.id(), usuario.nome(), usuario.email(), usuario.senhaHash()));
            return usuario;
        } catch (DataIntegrityViolationException e) {
            // dois cadastros simultâneos com o mesmo e-mail
            throw new EmailJaCadastradoException();
        }
    }
}
