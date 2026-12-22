package br.com.fiapx.auth.adapter.in.web;

import br.com.fiapx.auth.application.CadastrarUsuarioUseCase;
import br.com.fiapx.auth.domain.Usuario;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;

@RestController
@RequestMapping("/api/auth")
class CadastroController {

    private final CadastrarUsuarioUseCase cadastrar;

    CadastroController(CadastrarUsuarioUseCase cadastrar) {
        this.cadastrar = cadastrar;
    }

    @PostMapping("/cadastro")
    ResponseEntity<UsuarioResponse> cadastrar(@Valid @RequestBody CadastroRequest request) {
        Usuario usuario = cadastrar.executar(request.nome(), request.email(), request.senha());
        return ResponseEntity
                .created(URI.create("/api/auth/usuarios/" + usuario.id()))
                .body(new UsuarioResponse(usuario.id(), usuario.nome(), usuario.email()));
    }
}
