package br.com.fiapx.auth.adapter.in.web;

import br.com.fiapx.auth.application.CadastrarUsuarioUseCase;
import br.com.fiapx.auth.domain.EmailJaCadastradoException;
import br.com.fiapx.auth.domain.Usuario;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.UUID;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(CadastroController.class)
class CadastroControllerTest {

    private static final String BODY = """
            {"nome":"Ana","email":"ana@exemplo.com","senha":"senha123"}
            """;

    @Autowired
    MockMvc mvc;

    @MockitoBean
    CadastrarUsuarioUseCase useCase;

    @Test
    void retorna201SemExporSenha() throws Exception {
        when(useCase.executar("Ana", "ana@exemplo.com", "senha123"))
                .thenReturn(new Usuario(UUID.randomUUID(), "Ana", "ana@exemplo.com", "hash"));

        mvc.perform(post("/api/auth/cadastro").contentType(MediaType.APPLICATION_JSON).content(BODY))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.email").value("ana@exemplo.com"))
                .andExpect(jsonPath("$.senhaHash").doesNotExist());
    }

    @Test
    void retorna409ParaEmailDuplicado() throws Exception {
        when(useCase.executar("Ana", "ana@exemplo.com", "senha123"))
                .thenThrow(new EmailJaCadastradoException());

        mvc.perform(post("/api/auth/cadastro").contentType(MediaType.APPLICATION_JSON).content(BODY))
                .andExpect(status().isConflict());
    }

    @Test
    void retorna400ParaDadosInvalidos() throws Exception {
        mvc.perform(post("/api/auth/cadastro").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"nome\":\"\",\"email\":\"x\",\"senha\":\"1\"}"))
                .andExpect(status().isBadRequest());
    }
}
