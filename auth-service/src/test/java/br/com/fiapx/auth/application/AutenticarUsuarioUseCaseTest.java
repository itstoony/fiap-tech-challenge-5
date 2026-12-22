package br.com.fiapx.auth.application;

import br.com.fiapx.auth.domain.CredenciaisInvalidasException;
import br.com.fiapx.auth.domain.Usuario;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AutenticarUsuarioUseCaseTest {

    private final Usuario usuario = new Usuario(UUID.randomUUID(), "Ana", "ana@exemplo.com", "hash");

    @Mock
    UsuarioRepository repository;

    @Mock
    CodificadorSenha codificador;

    @Mock
    GeradorToken gerador;

    @InjectMocks
    AutenticarUsuarioUseCase useCase;

    @Test
    void retornaTokenComCredenciaisValidas() {
        when(repository.buscarPorEmail("ana@exemplo.com")).thenReturn(Optional.of(usuario));
        when(codificador.confere("senha123", "hash")).thenReturn(true);
        when(gerador.gerar(usuario)).thenReturn("token");

        assertEquals("token", useCase.executar("ANA@exemplo.com", "senha123"));
    }

    @Test
    void rejeitaSenhaErrada() {
        when(repository.buscarPorEmail("ana@exemplo.com")).thenReturn(Optional.of(usuario));

        assertThrows(CredenciaisInvalidasException.class, () -> useCase.executar("ana@exemplo.com", "errada"));
    }

    @Test
    void rejeitaUsuarioInexistente() {
        when(repository.buscarPorEmail("ana@exemplo.com")).thenReturn(Optional.empty());

        assertThrows(CredenciaisInvalidasException.class, () -> useCase.executar("ana@exemplo.com", "senha123"));
    }
}
