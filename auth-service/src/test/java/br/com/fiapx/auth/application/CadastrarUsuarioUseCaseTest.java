package br.com.fiapx.auth.application;

import br.com.fiapx.auth.domain.EmailJaCadastradoException;
import br.com.fiapx.auth.domain.Usuario;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CadastrarUsuarioUseCaseTest {

    @Mock
    UsuarioRepository repository;

    @Mock
    CodificadorSenha codificador;

    @InjectMocks
    CadastrarUsuarioUseCase useCase;

    @Test
    void cadastraComEmailNormalizadoESenhaCodificada() {
        when(codificador.codificar("senha123")).thenReturn("hash");
        when(repository.salvar(any())).thenAnswer(i -> i.getArgument(0));

        Usuario usuario = useCase.executar("Ana", " ANA@exemplo.com ", "senha123");

        assertEquals("ana@exemplo.com", usuario.email());
        assertEquals("hash", usuario.senhaHash());
    }

    @Test
    void rejeitaEmailDuplicado() {
        when(repository.existePorEmail("ana@exemplo.com")).thenReturn(true);

        assertThrows(EmailJaCadastradoException.class,
                () -> useCase.executar("Ana", "ana@exemplo.com", "senha123"));
        verify(repository, never()).salvar(any());
    }
}
